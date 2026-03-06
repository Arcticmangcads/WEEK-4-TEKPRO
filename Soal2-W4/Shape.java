abstract class Shape {
  String shapeName;
  
  public Shape (String shapeName) {
    this.shapeName = shapeName;
  }

  abstract public double area();
  @Override
  public String toString() {
    return shapeName;
  }
}