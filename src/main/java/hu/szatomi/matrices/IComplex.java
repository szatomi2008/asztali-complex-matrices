package hu.szatomi.matrices;

public interface IComplex {
    double getReal();
    double getImag();
    void setReal(double real);
    void setImag(double imag);

    double abs();
    Double arg();
    IComplex conjugate();

    IComplex add(IComplex other);
    IComplex add(double real);

    IComplex subtract(IComplex other);
    IComplex subtract(double real);

    IComplex multiply(IComplex other);
    IComplex multiply(double real);

    boolean isZero();
    boolean isReal();
    boolean isUnity();

    int hashCode();
    boolean equals(Object other);

    String toString();
}
