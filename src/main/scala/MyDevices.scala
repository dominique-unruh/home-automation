package de.unruh.homeautomation

import devices.{ParasollDoorWindowSensor, RodretRemote, SiterwellThermostat, SleepAsAndroid, SonoffTemperatureHumidity, SonoffThermostat, TradfriBulb, TredansenBlind, TretaktPlug}

import de.unruh.homeautomation.interfaces.{Description, OpenClosed}

object MyDevices {
  given mqtt: Mqtt = Mqtt()
  lazy val bedroomCeilingLight = TradfriBulb("zigbee2mqtt/light_bedroom_ceiling")
  lazy val remote1 = RodretRemote("zigbee2mqtt/rodret_remote_1")
  lazy val windowBedroom = ParasollDoorWindowSensor(topic="zigbee2mqtt/window_bedroom",
    description="Bedroom window")
  lazy val varmblixt = TretaktPlug("zigbee2mqtt/tretakt_plug_1")
  lazy val unused1 = TradfriBulb("zigbee2mqtt/light_cozyroom_ceiling")
  lazy val livingroomCeilingLightRight = TradfriBulb("zigbee2mqtt/light_living_ceiling_right")
  lazy val livingroomCeilingLightLeft = TradfriBulb("zigbee2mqtt/light_living_ceiling_left")
  lazy val floodlightTop = TradfriBulb("zigbee2mqtt/floodlight_top")
  // TODO: This is a bulb without color mode
  lazy val floodlightSide = TradfriBulb("zigbee2mqtt/floodlight_side")
  lazy val blindsBedroom = TredansenBlind("zigbee2mqtt/blinds_bedroom", windowBedroom)
  lazy val windows: Seq[OpenClosed & Description] = Seq(windowBedroom)
  lazy val sleepAsAndroid: SleepAsAndroid.type = SleepAsAndroid
  lazy val heatingBedroom = SiterwellThermostat("zigbee2mqtt/heating_bedroom")
  lazy val temperatureHumidityBedroom = SonoffTemperatureHumidity("zigbee2mqtt/temp_humidity_1")
}
