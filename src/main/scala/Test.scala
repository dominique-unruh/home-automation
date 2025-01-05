package de.unruh.homeautomation

import MyDevices.{mqtt, *}
import Utils.{logObservable, onChange, peek}

import de.unruh.homeautomation.controller.{Controller, ControllerBase}

import scala.util.Random



object Test {
  private var pingNo = 0
  def ping(): Unit = synchronized {
    pingNo += 1
    println(s"Ping: $pingNo")
  }
  
  def main(args: Array[String]): Unit = {
//    logObservable(temperatureHumidityBedroom.humidity)
    logObservable(temperatureHumidityBedroom.temperature)
    logObservable(heatingBedroom.temperature)
    logObservable(heatingBedroom.targetTemperature)

    Thread.sleep(5)
    heatingBedroom.setTargetTemperature(Random.between(15, 24))
  }
}
