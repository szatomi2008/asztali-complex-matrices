package hu.szatomi.matrices;

public interface IMatrix {
    IComplex[][] getData();
    void setData(IComplex[][] data);

    int getRows();
    int getCols();

    IComplex get(int row, int col);
    void set(int row, int col, IComplex value);

    void fill(IComplex value);

    IComplex[] getRow(int row);
    IComplex[] getCol(int col);

    IMatrix add(IMatrix other);
    IMatrix subtract(IMatrix other);
    IMatrix multiply(IMatrix other);
    IMatrix multiply(double scalar);

    IMatrix transpose();

    boolean isZero();
    boolean isIdentity();
    boolean isSquare();
    boolean isSymmetric();

    IComplex[] getDiagonal();
    IComplex[] getAntiDiagonal();
    IComplex det();

    int hashCode();
    boolean equals(Object other);
    String toString();
}
