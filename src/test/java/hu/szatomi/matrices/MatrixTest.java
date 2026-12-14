package hu.szatomi.matrices;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class MatrixTest {
    private static IComplex c(double real, double imag) {
        return new Complex(real, imag);
    }

    private static IMatrix real(double[][] values) {
        IComplex[][] data = new IComplex[values.length][values[0].length];
        for (int i = 0; i < values.length; i++) {
            for (int j = 0; j < values[i].length; j++) {
                data[i][j] = new Complex(values[i][j]);
            }
        }
        return new Matrix(data);
    }

    private final IMatrix a = real(new double[][] {{1, 2}, {3, 4}});
    private final IMatrix b = real(new double[][] {{0, 1}, {1, 0}});
    private final IMatrix wide = real(new double[][] {{1, 2, 3}, {4, 5, 6}});

    @Test
    void createsZeroMatrix() {
        IMatrix zero = new Matrix(2, 3);
        assertEquals(2, zero.getRows());
        assertEquals(3, zero.getCols());
        assertTrue(zero.isZero());
    }

    @Test
    void rejectsInvalidSizes() {
        assertThrows(IllegalArgumentException.class, () -> new Matrix(0, 2));
        assertThrows(IllegalArgumentException.class, () -> new Matrix(new IComplex[0][0]));
        assertThrows(IllegalArgumentException.class, () -> new Matrix(new IComplex[][] {{c(1, 0)}, {c(1, 0), c(2, 0)}}));
    }

    @Test
    void getsAndSetsElements() {
        assertEquals(c(3, 0), a.get(1, 0));
        a.set(1, 0, c(0, 9));
        assertEquals(c(0, 9), a.get(1, 0));
    }

    @Test
    void getsAndSetsData() {
        IComplex[][] data = wide.getData();
        assertEquals(2, data.length);
        assertEquals(c(6, 0), data[1][2]);
        data[0][0] = c(100, 0);
        assertEquals(c(1, 0), wide.get(0, 0));
        a.setData(new IComplex[][] {{c(1, 1)}});
        assertEquals(1, a.getRows());
        assertEquals(1, a.getCols());
    }

    @Test
    void fillsWithValue() {
        IMatrix matrix = new Matrix(2, 2);
        matrix.fill(c(1, 1));
        matrix.get(0, 0).setReal(5);
        assertEquals(c(5, 1), matrix.get(0, 0));
        assertEquals(c(1, 1), matrix.get(1, 1));
    }

    @Test
    void getsRowsAndColumns() {
        assertArrayEquals(new IComplex[] {c(4, 0), c(5, 0), c(6, 0)}, wide.getRow(1));
        assertArrayEquals(new IComplex[] {c(2, 0), c(5, 0)}, wide.getCol(1));
    }

    @Test
    void adds() {
        assertEquals(real(new double[][] {{1, 3}, {4, 4}}), a.add(b));
        assertThrows(IllegalArgumentException.class, () -> a.add(wide));
    }

    @Test
    void subtracts() {
        assertEquals(real(new double[][] {{1, 1}, {2, 4}}), a.subtract(b));
        assertThrows(IllegalArgumentException.class, () -> a.subtract(wide));
    }

    @Test
    void multipliesMatrices() {
        assertEquals(real(new double[][] {{2, 1}, {4, 3}}), a.multiply(b));
        assertEquals(real(new double[][] {{9, 12, 15}, {19, 26, 33}}), a.multiply(wide));
        assertThrows(IllegalArgumentException.class, () -> wide.multiply(a));
    }

    @Test
    void multipliesComplexMatrices() {
        IMatrix i = new Matrix(new IComplex[][] {{c(0, 1), c(0, 0)}, {c(0, 0), c(0, 1)}});
        assertEquals(real(new double[][] {{-1, 0}, {0, -1}}), i.multiply(i));
    }

    @Test
    void multipliesByScalar() {
        assertEquals(real(new double[][] {{2, 4}, {6, 8}}), a.multiply(2));
    }

    @Test
    void transposes() {
        assertEquals(real(new double[][] {{1, 3}, {2, 4}}), a.transpose());
        assertEquals(real(new double[][] {{1, 4}, {2, 5}, {3, 6}}), wide.transpose());
    }

    @Test
    void doesNotChangeOperands() {
        a.add(b);
        a.multiply(b);
        a.transpose();
        assertEquals(real(new double[][] {{1, 2}, {3, 4}}), a);
    }

    @Test
    void recognizesSpecialMatrices() {
        assertTrue(new Matrix(3, 2).isZero());
        assertFalse(a.isZero());
        assertTrue(real(new double[][] {{1, 0}, {0, 1}}).isIdentity());
        assertFalse(a.isIdentity());
        assertFalse(real(new double[][] {{1, 0, 0}, {0, 1, 0}}).isIdentity());
        assertTrue(a.isSquare());
        assertFalse(wide.isSquare());
        assertTrue(b.isSymmetric());
        assertFalse(a.isSymmetric());
        assertFalse(wide.isSymmetric());
    }

    @Test
    void getsDiagonals() {
        assertArrayEquals(new IComplex[] {c(1, 0), c(4, 0)}, a.getDiagonal());
        assertArrayEquals(new IComplex[] {c(2, 0), c(3, 0)}, a.getAntiDiagonal());
        assertThrows(IllegalStateException.class, wide::getDiagonal);
        assertThrows(IllegalStateException.class, wide::getAntiDiagonal);
    }

    @Test
    void calculatesDeterminant() {
        assertEquals(c(-2, 0), a.det());
        assertEquals(c(-1, 0), b.det());
        assertEquals(c(5, 0), real(new double[][] {{5}}).det());
        assertEquals(c(18, 0), real(new double[][] {{2, 0, 1}, {1, 3, 2}, {1, 1, 4}}).det());
        assertEquals(c(0, 0), real(new double[][] {{1, 2, 3}, {4, 5, 6}, {7, 8, 9}}).det());
        assertThrows(IllegalStateException.class, wide::det);
    }

    @Test
    void calculatesComplexDeterminant() {
        IMatrix matrix = new Matrix(new IComplex[][] {{c(1, 1), c(2, 0)}, {c(0, 1), c(1, -1)}});
        assertEquals(c(2, -2), matrix.det());
    }

    @Test
    void comparesByValue() {
        assertEquals(real(new double[][] {{1, 2}, {3, 4}}), a);
        assertEquals(real(new double[][] {{1, 2}, {3, 4}}).hashCode(), a.hashCode());
        assertNotEquals(b, a);
        assertNotEquals(wide, a);
        assertNotEquals(a, null);
    }

    @Test
    void formatsAsText() {
        String expected = "[1, 2]" + System.lineSeparator() + "[3, 4]";
        assertEquals(expected, a.toString());
    }

    private static void assertArrayEquals(IComplex[] expected, IComplex[] actual) {
        org.junit.jupiter.api.Assertions.assertArrayEquals(expected, actual);
    }
}
