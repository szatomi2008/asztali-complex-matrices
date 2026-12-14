package hu.szatomi.matrices;

import java.util.Arrays;

public class Matrix implements IMatrix {
    private IComplex[][] data;

    public Matrix(int rows, int cols) {
        if (rows < 1 || cols < 1) {
            throw new IllegalArgumentException("A matrix needs at least one row and one column.");
        }
        data = new IComplex[rows][cols];
        fill(new Complex(0));
    }

    public Matrix(IComplex[][] data) {
        setData(data);
    }

    @Override
    public IComplex[][] getData() {
        IComplex[][] copy = new IComplex[getRows()][];
        for (int i = 0; i < copy.length; i++) {
            copy[i] = data[i].clone();
        }
        return copy;
    }

    @Override
    public void setData(IComplex[][] data) {
        if (data == null || data.length == 0 || data[0] == null || data[0].length == 0) {
            throw new IllegalArgumentException("A matrix needs at least one row and one column.");
        }
        IComplex[][] copy = new IComplex[data.length][];
        for (int i = 0; i < data.length; i++) {
            if (data[i] == null || data[i].length != data[0].length) {
                throw new IllegalArgumentException("All rows must have the same length.");
            }
            copy[i] = data[i].clone();
        }
        this.data = copy;
    }

    @Override
    public int getRows() {
        return data.length;
    }

    @Override
    public int getCols() {
        return data[0].length;
    }

    @Override
    public IComplex get(int row, int col) {
        return data[row][col];
    }

    @Override
    public void set(int row, int col, IComplex value) {
        data[row][col] = value;
    }

    @Override
    public void fill(IComplex value) {
        for (int i = 0; i < getRows(); i++) {
            for (int j = 0; j < getCols(); j++) {
                data[i][j] = new Complex(value.getReal(), value.getImag());
            }
        }
    }

    @Override
    public IComplex[] getRow(int row) {
        return data[row].clone();
    }

    @Override
    public IComplex[] getCol(int col) {
        IComplex[] column = new IComplex[getRows()];
        for (int i = 0; i < column.length; i++) {
            column[i] = data[i][col];
        }
        return column;
    }

    @Override
    public IMatrix add(IMatrix other) {
        requireSameSize(other);
        Matrix result = new Matrix(getRows(), getCols());
        for (int i = 0; i < getRows(); i++) {
            for (int j = 0; j < getCols(); j++) {
                result.data[i][j] = data[i][j].add(other.get(i, j));
            }
        }
        return result;
    }

    @Override
    public IMatrix subtract(IMatrix other) {
        requireSameSize(other);
        Matrix result = new Matrix(getRows(), getCols());
        for (int i = 0; i < getRows(); i++) {
            for (int j = 0; j < getCols(); j++) {
                result.data[i][j] = data[i][j].subtract(other.get(i, j));
            }
        }
        return result;
    }

    @Override
    public IMatrix multiply(IMatrix other) {
        if (getCols() != other.getRows()) {
            throw new IllegalArgumentException("The number of columns must equal the number of rows of the other matrix.");
        }
        Matrix result = new Matrix(getRows(), other.getCols());
        for (int i = 0; i < result.getRows(); i++) {
            for (int j = 0; j < result.getCols(); j++) {
                IComplex sum = new Complex(0);
                for (int k = 0; k < getCols(); k++) {
                    sum = sum.add(data[i][k].multiply(other.get(k, j)));
                }
                result.data[i][j] = sum;
            }
        }
        return result;
    }

    @Override
    public IMatrix multiply(double scalar) {
        Matrix result = new Matrix(getRows(), getCols());
        for (int i = 0; i < getRows(); i++) {
            for (int j = 0; j < getCols(); j++) {
                result.data[i][j] = data[i][j].multiply(scalar);
            }
        }
        return result;
    }

    @Override
    public IMatrix transpose() {
        Matrix result = new Matrix(getCols(), getRows());
        for (int i = 0; i < getRows(); i++) {
            for (int j = 0; j < getCols(); j++) {
                result.data[j][i] = data[i][j];
            }
        }
        return result;
    }

    @Override
    public boolean isZero() {
        for (IComplex[] row : data) {
            for (IComplex value : row) {
                if (!value.isZero()) {
                    return false;
                }
            }
        }
        return true;
    }

    @Override
    public boolean isIdentity() {
        if (!isSquare()) {
            return false;
        }
        for (int i = 0; i < getRows(); i++) {
            for (int j = 0; j < getCols(); j++) {
                boolean correct = i == j ? data[i][j].isUnity() : data[i][j].isZero();
                if (!correct) {
                    return false;
                }
            }
        }
        return true;
    }

    @Override
    public boolean isSquare() {
        return getRows() == getCols();
    }

    @Override
    public boolean isSymmetric() {
        if (!isSquare()) {
            return false;
        }
        for (int i = 0; i < getRows(); i++) {
            for (int j = i + 1; j < getCols(); j++) {
                if (!data[i][j].equals(data[j][i])) {
                    return false;
                }
            }
        }
        return true;
    }

    @Override
    public IComplex[] getDiagonal() {
        requireSquare();
        IComplex[] diagonal = new IComplex[getRows()];
        for (int i = 0; i < diagonal.length; i++) {
            diagonal[i] = data[i][i];
        }
        return diagonal;
    }

    @Override
    public IComplex[] getAntiDiagonal() {
        requireSquare();
        IComplex[] antiDiagonal = new IComplex[getRows()];
        for (int i = 0; i < antiDiagonal.length; i++) {
            antiDiagonal[i] = data[i][getCols() - 1 - i];
        }
        return antiDiagonal;
    }

    @Override
    public IComplex det() {
        requireSquare();
        if (getRows() == 1) {
            return data[0][0];
        }
        IComplex sum = new Complex(0);
        for (int j = 0; j < getCols(); j++) {
            IComplex term = data[0][j].multiply(minor(0, j).det());
            sum = j % 2 == 0 ? sum.add(term) : sum.subtract(term);
        }
        return sum;
    }

    @Override
    public int hashCode() {
        return Arrays.deepHashCode(data);
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof IMatrix matrix)) {
            return false;
        }
        return Arrays.deepEquals(data, matrix.getData());
    }

    @Override
    public String toString() {
        StringBuilder text = new StringBuilder();
        for (int i = 0; i < getRows(); i++) {
            if (i > 0) {
                text.append(System.lineSeparator());
            }
            text.append(Arrays.toString(data[i]));
        }
        return text.toString();
    }

    private Matrix minor(int skipRow, int skipCol) {
        Matrix result = new Matrix(getRows() - 1, getCols() - 1);
        for (int i = 0; i < getRows(); i++) {
            for (int j = 0; j < getCols(); j++) {
                if (i != skipRow && j != skipCol) {
                    int row = i < skipRow ? i : i - 1;
                    int col = j < skipCol ? j : j - 1;
                    result.data[row][col] = data[i][j];
                }
            }
        }
        return result;
    }

    private void requireSameSize(IMatrix other) {
        if (getRows() != other.getRows() || getCols() != other.getCols()) {
            throw new IllegalArgumentException("The matrices must have the same size.");
        }
    }

    private void requireSquare() {
        if (!isSquare()) {
            throw new IllegalStateException("The matrix must be square.");
        }
    }
}
