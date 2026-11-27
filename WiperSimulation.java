final double HUMIDITYTHRESH = 60.0;

String getWiperAction(double humidity)
  if (humidity <= HUMIDITYTHRESH) {
    return "Don't operate, Lens is clear";
  } else if (humidity < 75.0) {
    return "Trigger Wiper on Low speed, 1 wipe every 4 seconds";
  } else if (humidity < 90.0) {
    return "Trigger Wiper Medium Speed, 1 wipe every two seconds";
  } else {
    return "Trigger Wiper High Speed, Continous wipe";
  }
}

void main() {
  Random rand = new Random();
  double humidity = 35.0 + rand.nextInt(64);

  IO.println("Simulated Humidity: " + humidity + "%");
  IO.println("Action: " + getWiperAction(humidity));
}
