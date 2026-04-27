# Mobile Development & IoT

Built for the **ENSAM Casablanca** "Dev Mobile et IoT" module (S8).

## Labs

| Lab                                  | Topics                                                                                                                                                                 |
| ------------------------------------ | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| [Android](Android/)                  | Java activities, lists, audio playback and Google Maps                                                                                                                 |
| [Flutter](Flutter/)                  | Five UI exercises and a mini quiz in Dart                                                                                                                              |
| [IoT](IoT/TP-01/)                    | ESP32 simulations in Wokwi, [NodeMCU circuits](IoT/TP-01/A15_Physical/) and MQTT dashboards                                                                            |
| [Node-RED Workshops](IoT/Workshops/) | [Stadium monitoring](IoT/Workshops/Stadium-Monitoring/), [motor diagnostics](IoT/Workshops/Motor-Diagnostics/) and [factory supervision](IoT/Workshops/SCADA-Factory/) |

## Quick Start

- Open `Android/` in Android Studio and set `MAPS_API_KEY` in `local.properties`.
- Run `flutter pub get` and `flutter run` from `Flutter/`.
- Open a [Wokwi simulation](IoT/TP-01/#wokwi-simulations) and import its `flows.json` into Node-RED.

> [!NOTE]
> Set your Wi-Fi credentials locally for the NodeMCU circuits. For SCADA uploads, set `THINGSPEAK_WRITE_API_KEY` in the Node-RED environment.

## Contributors

- [IoT circuit labs](IoT/TP-01/report/) · Imane Saoudi, Nouhaila Nokry, Abdellah Moghandez and Mohamed Amane.
- [Node-RED workshops](https://github.com/iKawtar/IOT_Projects) · Oumaima Dribi Alaoui and Kawtar Sahili.

---

<p align="center">Made with ❤️ by <a href="https://rabraghib.com/">Rabyâ RAGHIB</a> &amp; <a href="#contributors">Contributors</a></p>
