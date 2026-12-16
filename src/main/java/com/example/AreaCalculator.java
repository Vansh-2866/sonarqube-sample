package com.example;

public class AreaCalculator {

    public static double circleArea(double radius) {
        if (radius < 0) {
            throw new IllegalArgumentException("Radius cannot be negative");
        }
        return Math.PI * radius * radius;
    }

    public static double rectangleArea(double length, double width) {
        if (length < 0 || width < 0) {
            throw new IllegalArgumentException("Dimensions cannot be negative");
        }
        return length * width;
    }

    public static void main(String[] args) {
        System.out.println("Circle area (r=5): " + circleArea(5));
        System.out.println("Rectangle area (4x6): " + rectangleArea(4, 6));
    }
}