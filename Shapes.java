abstract class Shape {
    private String color;
    
    public Shape(String color) {
        this.color = color;
    }
    
    public String getColor() {
        return color;
    }
    
    public abstract double area();
}

class Triangle extends Shape {
    
    private double base;
    private double height;
    
    public Triangle(String color, double base, double height) {
        super(color);
        this.base = base;
        this.height = height;
    }
    
    @Override
    public double area() {
        return 0.5 * base * height;
    }
}

class Square extends Shape {
    
    private double side;
    
    public Square(String color, double side) {
        super(color);
        this.side = side;
    }
    
    @Override
    public double area() {
        return side * side;
    }
}

public class Main {
    public static void main(String[] args) {
        Shape triangle = new Triangle("Red", 10, 5);
        Shape square = new Square("Blue", 4);
        
        System.out.println("Triangle Area:" + triangle.area());
        System.out.println("Square Area: " + square.area());
        
        System.out.println("Triangle Color:" + triangle.getColor());
        System.out.println("Square Color:" + square.getColor());
    }
}