package org.example;

public class IsoscelesRightTriangle extends RightTriangle {
    public IsoscelesRightTriangle(double side) {
        super(side, side);
    }

    @Override
    public int numberOfSides() {
        return 3;
    }
}