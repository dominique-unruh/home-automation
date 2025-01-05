package de.unruh.homeautomation
package interfaces

import monix.reactive.Observable

trait Thermostat extends TemperatureSensor {
  def targetTemperature: Observable[Double]
  def setTargetTemperature(temperature: Double): Unit
  def temperature: Observable[Double]
}
