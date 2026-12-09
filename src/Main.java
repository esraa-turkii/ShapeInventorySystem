
import java.util.Map;

public class Main {

    public static void main(String[] args) {

        // Create ShapeManager
        ShapeManager manager = new ShapeManager();

        // Add shapes
        manager.addShape(new Circle(1, "Red", 3));
        manager.addShape(new Rectangle(2, "Blue", 4, 5));
        manager.addShape(new Circle(3, "Green", 1));
        manager.addShape(new Triangle(4, "Red", 6, 4));
        manager.addShape(new Square(5, "Blue", 4));

        // Display all shapes
        System.out.println("All shapes:");
        manager.displayAll();

        // Total area by color
        System.out.println("\nTotal area by color:");

        Map<String, Double> totals =
                manager.getTotalAreaByColor();

        for (Map.Entry<String, Double> entry : totals.entrySet()) {
            System.out.println(entry.getKey() + " -> " + entry.getValue());
        }

        // Count shapes by color
        System.out.println("\nShape count by color:");

        Map<String, Integer> counts =
                manager.getShapeCountByColor();

        for (Map.Entry<String, Integer> entry : counts.entrySet()) {
            System.out.println(entry.getKey() + " -> " + entry.getValue());
        }

        // Find a shape
        System.out.println("\nLookup shape #2 by id:");

        manager.getShapeById(2).displayInfo();

        // Remove a shape
        System.out.println("\nRemoving shape #2...");

        manager.removeShape(2);

        // Display remaining shapes
        manager.displayAll();
    }
}
