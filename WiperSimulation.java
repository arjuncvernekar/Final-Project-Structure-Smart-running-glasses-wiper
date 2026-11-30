final double HUMIDITYTHRESH = 60.0;
final int TOTALCYCLES = 8;

String getWiperAction(double humidity) {
    if (humidity < 0 || humidity > 100) {
        return "Invalid humidity, must be 0% to 100%";
    }
    if (humidity <= HUMIDITYTHRESH) {
        return "Don't operate, lens is clear";
    } else if (humidity < 75.0) {
        return "Trigger Wiper Low Speed, 1 wipe every four seconds";
    } else if (humidity < 90.0) {
        return "Trigger Wiper Medium Speed, 1 wipe every two seconds";
    } else {
        return "Trigger Wiper High Speed, Continous wipe";
    }
}

void main() {
    Sensor sensor = new HumiditySensor("Running Glasses Frame");
    IO.println("Sensor: " + sensor.getSensorType());

    for (int cycle = 1; cycle <= TOTALCYCLES; cycle++) {
        double humidity = sensor.readValue();
        IO.println("Cycle " + cycle + " | Humidity: " + humidity + "% -> " + getWiperAction(humidity));
    }
}
