package ShapeDemo;

public class ShapeDemo {
    enum Shape {
        SQUARE(4),
        RECTANGLE(4),
        CIRCLE(0),
        TRAPEZOID(4),
        RHOMBUS(4),
        TRIANGLE(3),
        OVAL(0),
        HEXAGON(6);

        private final int numberOfSides;

        Shape(int numberOfSides) {
            this.numberOfSides = numberOfSides;
        }

        public int getNumberOfSides() {
            return numberOfSides;
        }
    }

    public static void main(String[] args) {
        System.out.println("Name     Initial Value      Ordinal Value");
        System.out.println("-----------------------------------------");
        for (Shape s : Shape.values()) {
            System.out.println(
                    s.name() +
                    "            " +
                    s.getNumberOfSides() +
                    "              " +
                    s.ordinal()

            );
        }
    }
}