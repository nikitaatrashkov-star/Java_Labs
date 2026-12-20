public class Lab3_1 {
    public static void main(String[] args) {
        WriterInfo writer = new WriterInfo();

        Triangle triangle = new Triangle(0, 0, 3, 4, 5, "разносторонний");
        Rectangle rectangle = new Rectangle(1, 1); // Частичный конструктор
        Circle circle = new Circle();

        rectangle.setWidth(4);
        rectangle.setHeight(5);

        circle.setX(2);
        circle.setY(3);
        circle.setRadius(3.5);

        writer.printInfo(triangle);
        writer.printInfo(rectangle);
        writer.printInfo(circle);
    }
}

class GeometricFigure {
    protected double x;
    protected double y;

    public GeometricFigure(double x, double y) {
        this.x = x;
        this.y = y;
    }

    public GeometricFigure(double x) {
        this.x = x;
        this.y = 0;
    }

    public GeometricFigure() {
        this.x = 0;
        this.y = 0;
    }

    public double getX() { return x; }
    public void setX(double x) { this.x = x; }
    public double getY() { return y; }
    public void setY(double y) { this.y = y; }

    public String getInfo() {
        return "Координаты центра: (" + x + "; " + y + ")";
    }

    public double calculateArea() {
        return 0.0;
    }
}

class Triangle extends GeometricFigure {
    private double side1;
    private double side2;
    private double side3;
    private String type;

    public Triangle(double x, double y, double side1, double side2, double side3, String type) {
        super(x, y);
        this.side1 = side1;
        this.side2 = side2;
        this.side3 = side3;
        this.type = type;
    }

    public Triangle(double side1, double side2, double side3) {
        super();
        this.side1 = side1;
        this.side2 = side2;
        this.side3 = side3;
        this.type = "неизвестно";
    }

    public Triangle() {
        super();
        this.side1 = 1;
        this.side2 = 1;
        this.side3 = 1;
        this.type = "равносторонний";
    }

    @Override
    public String getInfo() {
        return "Треугольник (" + type + ")\\n" +
               super.getInfo() + "\\n" +
               "Стороны: " + side1 + ", " + side2 + ", " + side3;
    }

    @Override
    public double calculateArea() {
        double p = (side1 + side2 + side3) / 2;
        return Math.sqrt(p * (p - side1) * (p - side2) * (p - side3));
    }
}

class Rectangle extends GeometricFigure {
    private double width;
    private double height;

    public Rectangle(double x, double y, double width, double height) {
        super(x, y);
        this.width = width;
        this.height = height;
    }

    public Rectangle(double width, double height) {
        super();
        this.width = width;
        this.height = height;
    }

    public Rectangle() {
        super();
        this.width = 1;
        this.height = 1;
    }

    public void setWidth(double width) { this.width = width; }
    public void setHeight(double height) { this.height = height; }

    @Override
    public String getInfo() {
        return "Прямоугольник\\n" +
               super.getInfo() + "\\n" +
               "Ширина: " + width + ", Высота: " + height;
    }

    @Override
    public double calculateArea() {
        return width * height;
    }
}

class Circle extends GeometricFigure {
    private double radius;

    public Circle(double x, double y, double radius) {
        super(x, y);
        this.radius = radius;
    }

    public Circle(double radius) {
        super();
        this.radius = radius;
    }

    public Circle() {
        super();
        this.radius = 1;
    }

    public void setRadius(double radius) { this.radius = radius; }

    @Override
    public String getInfo() {
        return "Окружность\\n" +
               super.getInfo() + "\\n" +
               "Радиус: " + radius;
    }

    @Override
    public double calculateArea() {
        return Math.PI * radius * radius;
    }
}

class WriterInfo {
    public void printInfo(GeometricFigure figure) {
        System.out.println(figure.getInfo());
        System.out.printf("Площадь: %.2f\\n", figure.calculateArea());
        System.out.println("-----------------------------------");
    }
}
