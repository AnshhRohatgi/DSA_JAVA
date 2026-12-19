
interface Drawable {
    void draw();

    default void SetColor(String Color) {
        System.out.println("The Color is seted to : " + Color);
    }
}

abstract class Shape implements Drawable { // Mistake 1st
    protected String Color;

    protected Shape(String Color) { // Mistake 4th
        this.Color = Color; // Mistake 2nd
    }

    public void DisplayColor() {
        System.out.println("Shape Color : " + Color);
    }

    abstract double Calc_Area(); // Mistake 3rd

    @Override
    public void draw() {
        System.out.println("Shape Color : " + Color);
    }
}

class Circle extends Shape {
    private double Radius; // Mistake 5th

    Circle(String Color, Double Radius) {
        super(Color);
        this.Radius = Radius; // Mistake 6th
    }

    @Override
    public double Calc_Area() {
        return Math.PI * Radius * Radius; // Mistake 7th
    }

    @Override
    public void draw() {
        System.out.println("Drawing a Circle with Radius " + Radius + " And Color is " + Color);
    }
}

public class Abs_interfaces {
    public static void main(String[] args) {

        Shape c = new Circle("RED", 5.0);

        c.draw();
        c.SetColor("WHITE");
        c.DisplayColor();
        System.out.println("Area : " + c.Calc_Area());

        // Shape s = new Shape();
        // s.SetColor("null");              
        
        // INVALID BECOZ SHAPE IS ABSTRACT CLASS
    }
}
