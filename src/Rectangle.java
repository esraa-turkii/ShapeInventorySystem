public class Rectangle extends Shape {

        private double width;
        private double height;

        public Rectangle(int id, String color, double width, double height) {
            super(id, color);
            this.width = width;
            this.height = height;
        }

        @Override
        public double calculateArea() {
            return width * height;
        }
    }
