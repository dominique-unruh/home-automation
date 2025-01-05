package de.unruh.homeautomation
package devices

import devices.TradfriBulbColor.*
import interfaces.{Battery, Brightness, ColorTemperature, Colored, Identify, OnOff, Thermostat}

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

/** https://www.zigbee2mqtt.io/devices/GS361A-H04.html
 *
 * Note: Triggering the initial status report does not work.
 * So one may have to wait for a long time until the observables have content,
 * unless one changes the target temperature.
 **/
class SiterwellThermostat(topic: String)(using mqtt: Mqtt)
  extends Zigbee2Mqtt[SiterwellThermostat.State](topic, "state"),
    Battery, Thermostat {

  Utils.logObservable(state)

  override val battery: Observable[Double] =
    state.map(_.battery / 100.0)

  override lazy val targetTemperature: Observable[Double] =
    state.map(_.current_heating_setpoint)

  override def setTargetTemperature(temperature: Double): Unit =
    setRaw("current_heating_setpoint", temperature.toString)

  override lazy val temperature: Observable[Double] =
    state.map(_.local_temperature)
}

object SiterwellThermostat {
  protected enum SystemMode derives ReadWriter { case off, auto, heat}
  protected enum RunningState derives ReadWriter { case idle, heat }
  protected enum LockUnlock derives ReadWriter { case LOCK, UNLOCK }
  protected enum OnOff derives ReadWriter { case ON, OFF }
  protected case class State(
                              away_mode: OnOff,
                              battery: Int,
                              child_lock: LockUnlock,
                              current_heating_setpoint: Double,
                              linkquality: Int,
                              local_temperature: Double,
                              preset: String,
                              system_mode: SystemMode,
                              valve_detection: OnOff,
                              window_detection: OnOff,
                            ) derives ReadWriter
}
