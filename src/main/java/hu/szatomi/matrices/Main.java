package hu.szatomi.matrices;

public class Main {
    public static void main(String[] args) {
        IComplex a = new Complex(3, 4);
        IComplex b = new Complex(1, -2);

        System.out.println("a = " + a);
        System.out.println("b = " + b);
        System.out.println("a + b = " + a.add(b));
        System.out.println("a - b = " + a.subtract(b));
        System.out.println("a * b = " + a.multiply(b));
        System.out.println("a * 2 = " + a.multiply(2));
        System.out.println("conjugate of a = " + a.conjugate());
        System.out.printf("|a| = %.4f%n", a.abs());
        System.out.printf("arg a = %.4f%n", a.arg());
        System.out.println("a is zero: " + a.isZero() + ", real: " + a.isReal() + ", unity: " + a.isUnity());
        System.out.println();

        IMatrix m = new Matrix(new IComplex[][] {
            {new Complex(1, 1), new Complex(2), new Complex(0, 1)},
            {new Complex(0), new Complex(1, -1), new Complex(3)},
            {new Complex(2, 2), new Complex(0, -1), new Complex(1)}
        });
        IMatrix n = new Matrix(new IComplex[][] {
            {new Complex(1), new Complex(0, 1)},
            {new Complex(2), new Complex(1, 1)},
            {new Complex(0), new Complex(3)}
        });

        System.out.println("M (" + m.getRows() + "x" + m.getCols() + "):");
        System.out.println(m);
        System.out.println("N (" + n.getRows() + "x" + n.getCols() + "):");
        System.out.println(n);
        System.out.println("M + M:");
        System.out.println(m.add(m));
        System.out.println("M - M:");
        System.out.println(m.subtract(m));
        System.out.println("M * N:");
        System.out.println(m.multiply(n));
        System.out.println("M * 2:");
        System.out.println(m.multiply(2));
        System.out.println("transpose of N:");
        System.out.println(n.transpose());
        System.out.println("row 0 of M: " + java.util.Arrays.toString(m.getRow(0)));
        System.out.println("column 1 of M: " + java.util.Arrays.toString(m.getCol(1)));
        System.out.println("diagonal of M: " + java.util.Arrays.toString(m.getDiagonal()));
        System.out.println("anti-diagonal of M: " + java.util.Arrays.toString(m.getAntiDiagonal()));
        System.out.println("det M = " + m.det());
        System.out.println("M is square: " + m.isSquare() + ", symmetric: " + m.isSymmetric()
            + ", zero: " + m.isZero() + ", identity: " + m.isIdentity());
        System.out.println("N is square: " + n.isSquare());
    }
}
