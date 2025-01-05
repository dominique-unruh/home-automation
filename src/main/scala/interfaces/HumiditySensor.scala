package de.unruh.homeautomation
package interfaces

import monix.reactive.Observable

trait HumiditySensor {
  /** Current relative humidity in % */
  def humidity: Observable[Double]
}
