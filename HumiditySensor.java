import java.util.Random; 

public class HumiditySensor implements Sensor {
  private final String location;
  private final Random rand;

  public HumiditySensor(String location) {
    this.location = location;
    this.rand = new Random();
  }

  @Override
  public double readValue() {
    return 35.0 + rand.nextInt(64);
  }

  @Override
  public String getSensorType() {
    return "Virtual Moisture Sensor (" + location + ")";
  }
}
