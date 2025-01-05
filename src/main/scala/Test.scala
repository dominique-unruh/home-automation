package de.unruh.homeautomation

import MyDevices.{mqtt, *}
import Utils.{onChange, peek}

import de.unruh.homeautomation.controller.{Controller, ControllerBase}



object Test {
  private var pingNo = 0
  def ping(): Unit = synchronized {
    pingNo += 1
    println(s"Ping: $pingNo")
  }
  
  def main(args: Array[String]): Unit = {
    onChange(temperatureHumidityBedroom.humidity,    h => println(s"Humidity:    $h"))
    onChange(temperatureHumidityBedroom.temperature, h => println(s"Temperature: $h"))
  }
}
