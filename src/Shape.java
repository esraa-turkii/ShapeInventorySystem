public abstract class Shape {

    private final int id;
    protected String color;

    public Shape(int id, String color) {
        this.id = id;
        this.color = color;
    }

    public abstract double calculateArea();

    public int getId() {
        return id;
    }

    public String getColor() {
        return color;
    }

    public void displayInfo() {
        System.out.println("#" + id + " "
                + this.getClass().getSimpleName()
                + " [" + color + "] area = "
                + calculateArea());
    }
}
