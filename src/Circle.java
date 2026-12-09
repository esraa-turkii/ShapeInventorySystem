public class Circle extends Shape {

    private double radius;

    public Circle(int id, String color, double radius) {
        super(id, color);
        this.radius = radius;
    }

    @Override
    public double calculateArea() {
        return Math.PI * radius * radius;
    }
}
