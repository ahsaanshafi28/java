import java.util.Scanner; 
 
class Shape { 
    protected String name; 
 
    public Shape(String name) { 
        this.name = name; 
    } 
 
    public void draw() { 
        System.out.println("Drawing a generic shape: " + name); 
    } 
 
    public void erase() { 
        System.out.println("Erasing a generic shape: " + name); 
    } 
} 
 
class Circle extends Shape { 
    private double radius; 
 
    public Circle(double radius) { 
        super("Circle"); 
        this.radius = radius; 
    } 
 
    @Override 
    public void draw() { 
        System.out.println("Drawing " + name + " with radius = " + radius); 
    } 
 
    @Override 
    public void erase() { 
        System.out.println("Erasing " + name + " (radius = " + radius + ")"); 
    } 
} 
 
class Triangle extends Shape { 
    private double base, height; 
 
    public Triangle(double base, double height) { 
        super("Triangle"); 
        this.base = base; 
        this.height = height; 
    } 
 
    @Override 
    public void draw() { 
        System.out.println("Drawing " + name + " with base = " + base + ", height = " + height); 
    } 
 
    @Override 
    public void erase() { 
        System.out.println("Erasing " + name); 
    } 
} 
 
class Square extends Shape { 
    private double side; 
 
    public Square(double side) { 
        super("Square"); 
        this.side = side; 
    } 
 
    @Override 
    public void draw() { 
        System.out.println("Drawing " + name + " with side = " + side); 
    } 
 
    @Override 
    public void erase() { 
        System.out.println("Erasing " + name); 
    } 
} 
 
public class ShapePolymorphism { 
    public static void main(String[] args) { 
        Scanner sc = new Scanner(System.in); 
 
        System.out.print("Enter Circle radius: "); 
        double r = sc.nextDouble(); 
        System.out.print("Enter Triangle base and height: "); 
        double b = sc.nextDouble(); 
        double h = sc.nextDouble(); 
        System.out.print("Enter Square side: "); 
        double s = sc.nextDouble(); 
 
        Shape[] shapes = { 
            new Circle(r), 
            new Triangle(b, h), 
            new Square(s) 
        }; 
 
        System.out.println("\n--- Demonstrating Runtime Polymorphism ---"); 
        for (Shape sh : shapes) { 
            sh.draw(); 
            sh.erase(); 
        } 
        sc.close(); 
    } 
} 