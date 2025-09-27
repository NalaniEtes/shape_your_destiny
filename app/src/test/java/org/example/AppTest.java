package org.example;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class AppTest {
    @Test
    public void testCircle() {
        Circle c = new Circle(5);
        assertEquals(Math.PI * 25, c.getArea(), 0.0001);
        assertEquals(2 * Math.PI * 5, c.getPerimeter(), 0.0001);
    }

    @Test
    public void testRectangle() {
        Rectangle r = new Rectangle(4, 6);
        assertEquals(24, r.getArea(), 0.0001);
        assertEquals(20, r.getPerimeter(), 0.0001);
        assertEquals(4, r.numberOfSides());
    }

    @Test
    public void testSquare() {
        Square s = new Square(4);
        assertEquals(16, s.getArea(), 0.0001);
        assertEquals(16, s.getPerimeter(), 0.0001);
        assertEquals(4, s.numberOfSides());
    }

    @Test
    public void testRightTriangle() {
        RightTriangle rt = new RightTriangle(3, 4);
        assertEquals(6, rt.getArea(), 0.0001);
        assertEquals(12, rt.getPerimeter(), 0.0001); 
        assertEquals(3, rt.numberOfSides());
    }

    @Test
    public void testIsoscelesRightTriangle() {
        IsoscelesRightTriangle irt = new IsoscelesRightTriangle(5);
        assertEquals(12.5, irt.getArea(), 0.0001);
        assertEquals(5 + 5 + Math.sqrt(50), irt.getPerimeter(), 0.0001);
        assertEquals(3, irt.numberOfSides());
    }
}
  
  
