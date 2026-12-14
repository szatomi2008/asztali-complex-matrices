package hu.szatomi.matrices;

import java.util.Objects;

public class Complex implements IComplex {
    private double real;
    private double imag;

    public Complex(double real, double imag) {
        this.real = real;
        this.imag = imag;
    }

    public Complex(double real) {
        this(real, 0);
    }

    @Override
    public double getReal() {
        return real;
    }

    @Override
    public double getImag() {
        return imag;
    }

    @Override
    public void setReal(double real) {
        this.real = real;
    }

    @Override
    public void setImag(double imag) {
        this.imag = imag;
    }

    @Override
    public double abs() {
        return Math.hypot(real, imag);
    }

    @Override
    public Double arg() {
        if (isZero()) {
            return null;
        }
        return Math.atan2(imag, real);
    }

    @Override
    public IComplex conjugate() {
        return new Complex(real, -imag);
    }

    @Override
    public IComplex add(IComplex other) {
        return new Complex(real + other.getReal(), imag + other.getImag());
    }

    @Override
    public IComplex add(double real) {
        return new Complex(this.real + real, imag);
    }

    @Override
    public IComplex subtract(IComplex other) {
        return new Complex(real - other.getReal(), imag - other.getImag());
    }

    @Override
    public IComplex subtract(double real) {
        return new Complex(this.real - real, imag);
    }

    @Override
    public IComplex multiply(IComplex other) {
        double newReal = real * other.getReal() - imag * other.getImag();
        double newImag = real * other.getImag() + imag * other.getReal();
        return new Complex(newReal, newImag);
    }

    @Override
    public IComplex multiply(double real) {
        return new Complex(this.real * real, imag * real);
    }

    @Override
    public boolean isZero() {
        return real == 0 && imag == 0;
    }

    @Override
    public boolean isReal() {
        return imag == 0;
    }

    @Override
    public boolean isUnity() {
        return real == 1 && imag == 0;
    }

    @Override
    public int hashCode() {
        return Objects.hash(real + 0.0, imag + 0.0);
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof IComplex complex)) {
            return false;
        }
        return real == complex.getReal() && imag == complex.getImag();
    }

    @Override
    public String toString() {
        if (imag == 0) {
            return format(real);
        }
        if (real == 0) {
            return format(imag) + "i";
        }
        String sign = imag < 0 ? " - " : " + ";
        return format(real) + sign + format(Math.abs(imag)) + "i";
    }

    private static String format(double number) {
        if (number == Math.rint(number) && Math.abs(number) < 1e15) {
            return String.valueOf((long) number);
        }
        return String.valueOf(number);
    }
}
