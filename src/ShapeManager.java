import java.util.HashMap;
import java.util.Map;

    public class ShapeManager {

        private Map<Integer, Shape> shapes = new HashMap<>();

        public void addShape(Shape shape) {
            shapes.put(shape.getId(), shape);
        }

        public void removeShape(int id) {
            shapes.remove(id);
        }

        public Shape getShapeById(int id) {
            return shapes.get(id);
        }

        public void displayAll() {
            for (Shape shape : shapes.values()) {
                shape.displayInfo();
            }
        }

        public Map<String, Double> getTotalAreaByColor() {
            Map<String, Double> totals = new HashMap<>();

            for (Shape shape : shapes.values()) {
                totals.merge(
                        shape.getColor(),
                        shape.calculateArea(),
                        Double::sum
                );
            }

            return totals;
        }

        public Map<String, Integer> getShapeCountByColor() {
            Map<String, Integer> counts = new HashMap<>();

            for (Shape shape : shapes.values()) {
                counts.merge(
                        shape.getColor(),
                        1,
                        Integer::sum
                );
            }

            return counts;
        }
    }
