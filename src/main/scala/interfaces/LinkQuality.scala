package de.unruh.homeautomation
package interfaces

import monix.reactive.Observable

trait LinkQuality {
  /** Link quality, in units of lqi */
  def linkQuality: Observable[Int]
}
