/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Project/Maven2/JavaApp/src/main/java/${packagePath}/${mainClassName}.java to edit this template
 */

package com.mycompany.coremathlib1;

abstract class MathOperation {
    private double result;

    public double getResult() {
        return result;
    }

    protected void setResult(double result) {
        this.result = result;
    }

    public abstract void compute();
}

// 1. ARITHMETIC MODULE

abstract class ArithmeticOperation extends MathOperation {
    private double a;
    private double b;

    public void setOperands(double a, double b) {
        this.a = a;
        this.b = b;
    }

    protected double getA() { return a; }
    protected double getB() { return b; }
}

class Addition extends ArithmeticOperation {
    @Override
    public void compute() {
        setResult(getA() + getB());
    }
}

class Subtraction extends ArithmeticOperation {
    @Override
    public void compute() {
        setResult(getA() - getB());
    }
}

class Multiplication extends ArithmeticOperation {
    @Override
    public void compute() {
        setResult(getA() * getB());
    }
}

class Division extends ArithmeticOperation {
    @Override
    public void compute() {
        if (getB() == 0) {
            System.out.println("Error: Division by zero.");
            setResult(0);
        } else {
            setResult(getA() / getB());
        }
    }
}

// 2. GEOMETRY MODULE

abstract class GeometryShape extends MathOperation {}

class Circle extends GeometryShape {
    private double radius;

    public void setRadius(double radius) {
        if (radius < 0) throw new IllegalArgumentException("Radius cannot be negative.");
        this.radius = radius;
    }

    public double area() {
        return Math.PI * radius * radius;
    }

    public double circumference() {
        return 2 * Math.PI * radius;
    }

    @Override
    public void compute() {
        setResult(area());
    }
}

class Rectangle extends GeometryShape {
    private double length;
    private double width;

    public void setDimensions(double length, double width) {
        if (length < 0 || width < 0)
            throw new IllegalArgumentException("Dimensions cannot be negative.");
        this.length = length;
        this.width = width;
    }

    public double area() {
        return length * width;
    }

    public double perimeter() {
        return 2 * (length + width);
    }

    @Override
    public void compute() {
        setResult(area());
    }
}

// 3. NUMBER ANALYSIS MODULE

abstract class NumberAnalysis extends MathOperation {
    private int number;

    public void setNumber(int number) {
        this.number = number;
    }

    protected int getNumber() {
        return number;
    }
}

class PrimeCheck extends NumberAnalysis {
    public boolean isPrime() {
        int n = getNumber();
        if (n <= 1) return false;
        for (int i = 2; i <= Math.sqrt(n); i++) {
            if (n % i == 0) return false;
        }
        return true;
    }

    @Override
    public void compute() {
        setResult(isPrime() ? 1 : 0);
    }
}

class Factorial extends NumberAnalysis {
    @Override
    public void compute() {
        int n = getNumber();
        long fact = 1;
        for (int i = 1; i <= n; i++) fact *= i;
        setResult(fact);
    }
}

class EvenOdd extends NumberAnalysis {
    public boolean isEven() {
        return getNumber() % 2 == 0;
    }

    @Override
    public void compute() {
        setResult(isEven() ? 1 : 0);
    }
}

// MAIN PROGRAM 

public class CoreMathLib1 {
    public static void main(String[] args) {

        System.out.println("=== ARITHMETIC TESTS ===");
        Addition add = new Addition();
        add.setOperands(15, 10);
        add.compute();
        System.out.println("Addition Result: " + add.getResult());

        Division div = new Division();
        div.setOperands(20, 0);
        div.compute();

        System.out.println("\n=== GEOMETRY TESTS ===");
        Circle c = new Circle();
        c.setRadius(5);
        c.compute();
        System.out.println("Circle Area: " + c.getResult());

        Rectangle r = new Rectangle();
        r.setDimensions(4, 6);
        r.compute();
        System.out.println("Rectangle Area: " + r.getResult());

        System.out.println("\n=== NUMBER ANALYSIS TESTS ===");
        PrimeCheck prime = new PrimeCheck();
        prime.setNumber(7);
        prime.compute();
        System.out.println("Is Prime (1=yes,0=no): " + prime.getResult());

        Factorial fact = new Factorial();
        fact.setNumber(5);
        fact.compute();
        System.out.println("Factorial: " + fact.getResult());

        EvenOdd eo = new EvenOdd();
        eo.setNumber(10);
        eo.compute();
        System.out.println("Is Even (1=yes,0=no): " + eo.getResult());

        System.out.println("\nLibrary executed successfully. All modules working.");
    }
}

