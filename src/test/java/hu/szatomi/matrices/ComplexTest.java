package hu.szatomi.matrices;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ComplexTest {
    private static final double DELTA = 1e-9;

    private final IComplex a = new Complex(3, 4);
    private final IComplex b = new Complex(1, -2);

    @Test
    void getsAndSetsParts() {
        assertEquals(3, a.getReal());
        assertEquals(4, a.getImag());
        a.setReal(5);
        a.setImag(-6);
        assertEquals(new Complex(5, -6), a);
    }

    @Test
    void calculatesAbsAndArg() {
        assertEquals(5, a.abs(), DELTA);
        assertEquals(0.9272952180016122, a.arg(), DELTA);
        assertEquals(Math.PI, new Complex(-1, 0).arg(), DELTA);
        assertEquals(-Math.PI / 2, new Complex(0, -1).arg(), DELTA);
    }

    @Test
    void argOfZeroIsNull() {
        assertNull(new Complex(0, 0).arg());
    }

    @Test
    void conjugates() {
        assertEquals(new Complex(3, -4), a.conjugate());
        assertEquals(new Complex(1, 2), b.conjugate());
    }

    @Test
    void adds() {
        assertEquals(new Complex(4, 2), a.add(b));
        assertEquals(new Complex(5, 4), a.add(2));
    }

    @Test
    void subtracts() {
        assertEquals(new Complex(2, 6), a.subtract(b));
        assertEquals(new Complex(1, 4), a.subtract(2));
    }

    @Test
    void multiplies() {
        assertEquals(new Complex(11, -2), a.multiply(b));
        assertEquals(new Complex(6, 8), a.multiply(2));
        assertEquals(new Complex(-1, 0), new Complex(0, 1).multiply(new Complex(0, 1)));
    }

    @Test
    void doesNotChangeOperands() {
        a.add(b);
        a.subtract(b);
        a.multiply(b);
        a.conjugate();
        assertEquals(new Complex(3, 4), a);
        assertEquals(new Complex(1, -2), b);
    }

    @Test
    void recognizesSpecialValues() {
        assertTrue(new Complex(0, 0).isZero());
        assertFalse(a.isZero());
        assertTrue(new Complex(7, 0).isReal());
        assertFalse(a.isReal());
        assertTrue(new Complex(1, 0).isUnity());
        assertFalse(new Complex(0, 1).isUnity());
        assertFalse(new Complex(2, 0).isUnity());
    }

    @Test
    void comparesByValue() {
        assertEquals(new Complex(3, 4), a);
        assertEquals(new Complex(3, 4).hashCode(), a.hashCode());
        assertNotEquals(new Complex(4, 3), a);
        assertNotEquals(a, null);
        assertNotEquals(a, "3 + 4i");
        assertEquals(new Complex(0, 0), new Complex(-0.0, -0.0));
        assertEquals(new Complex(0, 0).hashCode(), new Complex(-0.0, -0.0).hashCode());
    }

    @Test
    void formatsAsText() {
        assertEquals("3 + 4i", a.toString());
        assertEquals("1 - 2i", b.toString());
        assertEquals("5", new Complex(5, 0).toString());
        assertEquals("-2i", new Complex(0, -2).toString());
        assertEquals("0", new Complex(0, 0).toString());
        assertEquals("1.5 + 0.25i", new Complex(1.5, 0.25).toString());
    }
}
