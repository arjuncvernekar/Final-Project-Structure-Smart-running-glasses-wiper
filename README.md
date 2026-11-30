# Final-Project-Structure-Smart-running-glasses-wiper
Simulation of a weather-triggered wiper system for people who use glasses as they run.
## Project Goal
Java based software simulation of a weather-triggered wiper system for runners who wear glasses in rainy or humid conditions. The problem is that when a runner wears glasses in poor weather, they need to constantly wipe their glasses manually in order for them to see properly and it is repetitive
## MVP Scope
Virtual sensor simulation showing live humidity percentages
if/else logic to determine wiper frequency
## Input/Output
Example Input and Output
Runs automatically with no user input:
 Smart Running Glasses Wiper Simulation 
Sensor: Virtual Moisture Sensor
Cycle 1 | Humidity: 48.0% -> Don't operate, lens is clear
Cycle 2 | Humidity: 67.0% -> Trigger Wiper Low Speed, 1 wipe every four seconds
Cycle 3 | Humidity: 82.0% -> Trigger Wiper Medium Speed, 1 wipe every two seconds
Cycle 4 | Humidity: 94.0% -> Trigger Wiper High Speed, Continuous wipe
## Roadmap
- [x] MVP: Virtual humidity sensor using the Sensor interface
- [x] MVP: Threshold if and else logic to pick wiper speed
- [x] MVP: Automatic 8-cycle loop matching the flowchart
- [x] Save run results
## Future Schedule
Core simulation loop
Integration with a weather API in real time
Expanded UI and hardware mapping
## Tech Stack
Language: Java
Tools: Java libraries
## Demo: 
Video Link: https://youtu.be/OyiEO3JYhlc 
