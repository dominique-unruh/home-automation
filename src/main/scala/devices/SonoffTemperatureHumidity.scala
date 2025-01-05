package de.unruh.homeautomation
package devices

import interfaces.{Battery, HumiditySensor, LinkQuality, TemperatureSensor}
import monix.reactive.Observable
import upickle.default.ReadWriter

/** https://www.zigbee2mqtt.io/devices/SNZB-02D.html */
class SonoffTemperatureHumidity(topic: String)(implicit mqtt: Mqtt)
extends Zigbee2Mqtt[SonoffTemperatureHumidity.State](topic, "temperature"),
  TemperatureSensor, HumiditySensor, LinkQuality, Battery {
  override lazy val linkQuality: Observable[Int] =
    state.map(_.linkquality)

  override lazy val battery: Observable[Double] =
    state.map(_.battery / 100.0)

  override lazy val humidity: Observable[Double] =
    state.map(_.humidity)

  override lazy val temperature: Observable[Double] =
    state.map(_.temperature)
}

object SonoffTemperatureHumidity {
  protected case class State(temperature: Double, humidity: Double, linkquality: Int, battery: Int) derives ReadWriter
}
