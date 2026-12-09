
/*
 * ============================================================
 *                    MINI PROJECT 2: SHAPES
 * ============================================================
 *
 * Description:
 * A Java program that stores and analyses geometric shapes,
 * including circles and rectangles.
 *
 * Features:
 * 1. Create circles and rectangles.
 * 2. Calculate the area and perimeter of each shape.
 * 3. Calculate the total area of all shapes.
 * 4. Find the shape with the largest area.
 * 5. Count distinct shapes using a HashSet.
 * 6. Display shapes whose area is above a given limit.
 *
 * Concepts Practiced:
 * - Interfaces
 * - Classes and Objects
 * - Encapsulation
 * - Polymorphism
 * - Method Overriding
 * - ArrayList and HashSet
 * - equals() and hashCode()
 * - Input Validation
 *
 * ============================================================
 */

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Locale;
import java.util.Objects;
import java.util.Scanner;


// ============================================================
// 1. SHAPE INTERFACE
// Defines the common methods implemented by every shape.
// ============================================================

interface Shape {

    double area();

    double perimeter();
}


// ============================================================
// 2. CIRCLE CLASS
// Represents a circle using its radius.
// ============================================================

class Circle implements Shape {

    private final double radius;

    // Initializes the circle with its radius.
    public Circle(double radius) {
        this.radius = radius;
    }

    // Calculates the area of the circle.
    @Override
    public double area() {
        return Math.PI * radius * radius;
    }

    // Calculates the circumference of the circle.
    @Override
    public double perimeter() {
        return 2 * Math.PI * radius;
    }

    // Returns a readable description of the circle.
    @Override
    public String toString() {
        return String.format(
            Locale.US,
            "Circle (radius %.2f)",
            radius
        );
    }

    // Two circles are equal if they have the same radius.
    @Override
    public boolean equals(Object obj) {

        if (this == obj) {
            return true;
        }

        if (!(obj instanceof Circle)) {
            return false;
        }

        Circle other = (Circle) obj;

        return Double.compare(radius, other.radius) == 0;
    }

    // Generates a hash code based on the radius.
    @Override
    public int hashCode() {
        return Double.hashCode(radius);
    }
}


// ============================================================
// 3. RECTANGLE CLASS
// Represents a rectangle using its width and height.
// ============================================================

class Rectangle implements Shape {

    private final double width;
    private final double height;

    // Initializes the rectangle with its dimensions.
    public Rectangle(double width, double height) {
        this.width = width;
        this.height = height;
    }

    // Calculates the area of the rectangle.
    @Override
    public double area() {
        return width * height;
    }

    // Calculates the perimeter of the rectangle.
    @Override
    public double perimeter() {
        return 2 * (width + height);
    }

    // Returns a readable description of the rectangle.
    @Override
    public String toString() {
        return String.format(
            Locale.US,
            "Rectangle (width %.2f, height %.2f)",
            width,
            height
        );
    }

    // Two rectangles are equal if both dimensions match.
    @Override
    public boolean equals(Object obj) {

        if (this == obj) {
            return true;
        }

        if (!(obj instanceof Rectangle)) {
            return false;
        }

        Rectangle other = (Rectangle) obj;

        return Double.compare(width, other.width) == 0
            && Double.compare(height, other.height) == 0;
    }

    // Generates a hash code using both dimensions.
    @Override
    public int hashCode() {
        return Objects.hash(width, height);
    }
}


// ============================================================
// 4. MAIN CLASS
// Handles user input and analyses the stored shapes.
// ============================================================

public class Shapes {

    private static final Scanner sc = new Scanner(System.in);

    // Stores circles and rectangles in one collection.
    private static final ArrayList<Shape> shapes =
        new ArrayList<>();


    // ========================================================
    // READ A VALID AREA LIMIT
    // Accepts positive, zero, or negative finite numbers.
    // ========================================================

    private static double readAreaLimit() {

        while (true) {

            System.out.print("\nEnter the area limit: ");

            try {

                double limit = Double.parseDouble(
                    sc.nextLine().trim()
                );

                if (Double.isFinite(limit)) {
                    return limit;
                }

                System.out.println("Please enter a valid number.");

            } catch (NumberFormatException e) {

                System.out.println("Invalid input. Please try again.");
            }
        }
    }


    // ========================================================
    // READ SHAPES
    // Reads circles and rectangles until the user enters end.
    //
    // Input examples:
    // c 2.5  -> Circle with radius 2.5
    // r 3 4  -> Rectangle with width 3 and height 4
    // end    -> Finish entering shapes
    // ========================================================

    private static void readShapes() {

        System.out.println("========== SHAPE INPUT ==========");
        System.out.println("Enter: c radius");
        System.out.println("Enter: r width height");
        System.out.println("Type 'end' to finish.");

        while (true) {

            System.out.print("\nShape: ");

            String line = sc.nextLine().trim();

            // Stop reading when the user enters end.
            if (line.equalsIgnoreCase("end")) {
                break;
            }

            if (line.isEmpty()) {
                System.out.println("Please enter a shape.");
                continue;
            }

            // Separate the input into individual values.
            String[] parts = line.split("\\s+");

            try {

                String type = parts[0].toLowerCase(Locale.ROOT);

                // Create a circle.
                if (type.equals("c") && parts.length == 2) {

                    double radius = Double.parseDouble(parts[1]);

                    if (!Double.isFinite(radius) || radius <= 0) {
                        System.out.println(
                            "Radius must be greater than zero."
                        );
                        continue;
                    }

                    shapes.add(new Circle(radius));

                    System.out.println("Circle added successfully.");
                }

                // Create a rectangle.
                else if (type.equals("r") && parts.length == 3) {

                    double width = Double.parseDouble(parts[1]);
                    double height = Double.parseDouble(parts[2]);

                    if (!Double.isFinite(width)
                            || !Double.isFinite(height)
                            || width <= 0
                            || height <= 0) {

                        System.out.println(
                            "Width and height must be greater than zero."
                        );
                        continue;
                    }

                    shapes.add(new Rectangle(width, height));

                    System.out.println("Rectangle added successfully.");
                }

                // Handle incorrect commands or input formats.
                else {

                    System.out.println(
                        "Invalid format. Use c radius or r width height."
                    );
                }

            } catch (NumberFormatException e) {

                System.out.println(
                    "Invalid dimensions. Please enter valid numbers."
                );
            }
        }
    }


    // ========================================================
    // DISPLAY ALL SHAPES
    // Displays each shape with its area and perimeter.
    // ========================================================

    private static void displayShapes() {

        if (shapes.isEmpty()) {
            System.out.println("\nNo shapes have been entered.");
            return;
        }

        System.out.println("\n========== SHAPE DETAILS ==========");

        for (int i = 0; i < shapes.size(); i++) {

            Shape shape = shapes.get(i);

            System.out.println("\nShape " + (i + 1));
            System.out.println(shape);

            System.out.printf(
                Locale.US,
                "Area: %.2f%n",
                shape.area()
            );

            System.out.printf(
                Locale.US,
                "Perimeter: %.2f%n",
                shape.perimeter()
            );
        }
    }


    // ========================================================
    // CALCULATE TOTAL AREA
    // Adds the areas of all stored shapes.
    // ========================================================

    private static void displayTotalArea() {

        double totalArea = 0;

        for (Shape shape : shapes) {
            totalArea += shape.area();
        }

        System.out.printf(
            Locale.US,
            "%nTotal area: %.2f%n",
            totalArea
        );
    }


    // ========================================================
    // FIND THE BIGGEST SHAPE
    // Compares the areas of all shapes.
    // ========================================================

    private static void displayBiggestShape() {

        if (shapes.isEmpty()) {
            System.out.println("No shapes available.");
            return;
        }

        Shape biggest = shapes.get(0);

        for (Shape shape : shapes) {

            if (shape.area() > biggest.area()) {
                biggest = shape;
            }
        }

        System.out.println("\nBiggest shape: " + biggest);

        System.out.printf(
            Locale.US,
            "Area: %.2f%n",
            biggest.area()
        );
    }


    // ========================================================
    // COUNT DISTINCT SHAPES
    // HashSet automatically ignores duplicate shapes.
    // It uses equals() and hashCode() to identify duplicates.
    // ========================================================

    private static void displayDistinctShapes() {

        HashSet<Shape> uniqueShapes = new HashSet<>(shapes);

        System.out.println(
            "\nNumber of distinct shapes: " + uniqueShapes.size()
        );
    }


    // ========================================================
    // DISPLAY SHAPES ABOVE AN AREA LIMIT
    // Displays only shapes with an area greater than the limit.
    // ========================================================

    private static void displayShapesAboveLimit() {

        double limit = readAreaLimit();

        boolean found = false;

        System.out.printf(
            Locale.US,
            "%nShapes with area above %.2f:%n",
            limit
        );

        for (Shape shape : shapes) {

            if (shape.area() > limit) {

                System.out.println(shape);

                System.out.printf(
                    Locale.US,
                    "Area: %.2f%n",
                    shape.area()
                );

                found = true;
            }
        }

        if (!found) {
            System.out.println(
                "No shapes have an area above this limit."
            );
        }
    }


    // ========================================================
    // MAIN METHOD
    // Controls the execution of the application.
    // ========================================================

    public static void main(String[] args) {

        // Step 1: Read shapes entered by the user.
        readShapes();

        // Step 2: Display each shape and its measurements.
        displayShapes();

        // Step 3: Calculate the total area.
        displayTotalArea();

        // Step 4: Find the shape with the biggest area.
        displayBiggestShape();

        // Step 5: Count the distinct shapes.
        displayDistinctShapes();

        // Step 6: Display shapes above the chosen area limit.
        if (!shapes.isEmpty()) {
            displayShapesAboveLimit();
        }

        System.out.println("\nShape analysis completed.");

        sc.close();
    }
}
