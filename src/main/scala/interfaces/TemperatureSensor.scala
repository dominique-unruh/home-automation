package de.unruh.homeautomation
package interfaces

import monix.reactive.Observable

trait TemperatureSensor {
  /** Current temperature in Celsius */
  def temperature: Observable[Double]
}
