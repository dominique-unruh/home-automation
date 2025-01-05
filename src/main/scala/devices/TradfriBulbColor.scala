package de.unruh.homeautomation
package devices

import TradfriBulbColor.*
import interfaces.{Brightness, ColorTemperature, Colored, Identify, OnOff}

import de.unruh.homeautomation.devices.TradfriBulb.ColorXY
import monix.execution.Cancelable
import monix.execution.ChannelType.MultiProducer
import monix.reactive.observers.Subscriber
import monix.reactive.subjects.BehaviorSubject
import monix.reactive.{Observable, OverflowStrategy}
import upickle.default.{ReadWriter, read}
import monix.execution.Scheduler.Implicits.global

import java.awt.Color
import java.awt.color.ColorSpace
import scala.compiletime.uninitialized
import scala.concurrent.duration.Duration

/** https://www.zigbee2mqtt.io/devices/LED2109G6.html **/
class TradfriBulbColor(topic: String)(using mqtt: Mqtt)
  extends TradfriBulb(topic), Colored {

  override def setColor(color: Color): Unit = {
    val xyz = xyzColorSpace.fromRGB(color.getRGBComponents(null))
    val sum = xyz(0) + xyz(1) + xyz(2)
    val x = xyz(0) / sum
    val y = xyz(1) / sum
    val color2 = ColorXY(x,y)
    val json = upickle.default.write(color2)
    mqtt.publish(s"$topic/set/color", json)
  }

  override lazy val color: Observable[Color] =
    state.map { s =>
      val Y = .2f
      val z = 1 - s.color.x - s.color.y
      val Array(r,g,b) = xyzColorSpace.toRGB(Array(Y * s.color.x, Y * s.color.y, Y * z))
      val max = math.max(r, math.max(g, b))
      if (max == 0)
        Color.black
      else
        Color(r / max, g / max, b / max)
    }

  def colorLoop(activate: Boolean): Unit =
    if (activate)
      setRaw("effect", "colorloop")
    else
      setRaw("effect", "colorloop_stop")
}

object TradfriBulbColor {
  private val xyzColorSpace = ColorSpace.getInstance(ColorSpace.CS_CIEXYZ)
}