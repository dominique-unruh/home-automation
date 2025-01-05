package de.unruh.homeautomation
package devices

import devices.TradfriBulbColor.*
import interfaces.{Brightness, ColorTemperature, Colored, Identify, OnOff}

import monix.execution.Cancelable
import monix.execution.ChannelType.MultiProducer
import monix.execution.Scheduler.Implicits.global
import monix.reactive.observers.Subscriber
import monix.reactive.subjects.BehaviorSubject
import monix.reactive.{Observable, OverflowStrategy}
import upickle.default.{ReadWriter, read}

import java.awt.Color
import java.awt.color.ColorSpace
import scala.compiletime.uninitialized
import scala.concurrent.duration.Duration

/** https://www.zigbee2mqtt.io/devices/LED2109G6.html **/
class TradfriBulb(topic: String)(using mqtt: Mqtt)
  extends Zigbee2Mqtt[TradfriBulb.State](topic, "state"),
    OnOff, Identify, Brightness, ColorTemperature {

  override def setColorTemperature(temperature: Double): Unit = {
    val mired = ColorTemperature.kelvinToMired(temperature).toInt match {
      case mired if mired < 250 => 250
      case mired if mired > 454 => 454
      case mired => mired
    }
    setRaw("color_temp", mired.toString)
  }

  override lazy val colorTemperature: Observable[Double] =
    state.map { s => ColorTemperature.miredToKelvin(s.color_temp) }

  override def setOn(state: Boolean): Unit =
    setRaw("state", if (state) "ON" else "OFF")

  override def toggle(): Unit =
    setRaw("state", "TOGGLE")

  override lazy val isOn: Observable[Boolean] =
    state.map { _.state match {
      case "ON" => true
      case "OFF" => false
    }}

  override def setBrightness(brightness: Double): Unit = {
    setRaw("brightness", (brightness * 254).toInt.toString)
  }

  override lazy val brightness: Observable[Double] =
    state.map { s => s.brightness / 254.0 }

  override def identify(): Unit =
    setRaw("identify", "identify")
}

object TradfriBulb {
  protected case class State(brightness: Int, state: String, color: ColorXY, color_temp: Int) derives ReadWriter
  protected[devices] case class ColorXY(x: Float, y: Float) derives ReadWriter
}