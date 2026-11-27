void main() {
  double thresh = 60.0;
  double humidity = 78.0;

  IO.println("Simulated Humidity: " + humidity + "%");

  if (humidity <= thresh) {
    IO.println("Don't operate, Lens is clear");
  } else if (humidity < 75.0) {
      IO.println("Trigger Wiper on Low speed, 1 wipe every 4 seconds");
  } else if (humidity < 90.0) {
    IO.println("Trigger Wiper Medium Speed, 1 wipe every two seconds");
  } else {
    IO.println("Trigger Wiper High Speed, Continous wipe");
}

}
