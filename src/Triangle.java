public class Triangle extends Shape {

        private double base;
        private double height;

        public Triangle(int id, String color, double base, double height) {
            super(id, color);
            this.base = base;
            this.height = height;
        }

        @Override
        public double calculateArea() {
            return (base * height) / 2;
        }
    }
