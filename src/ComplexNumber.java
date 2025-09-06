public class ComplexNumber {
    private double real;
    private double imaginary;

    public ComplexNumber(double real, double imaginary) {
        this.real = real;
        this.imaginary = imaginary;
    }

    public double getReal() {return real;}
    public void setReal(double real) {this.real = real;}

    public double getImaginary() {return imaginary;}
    public void setImaginary(double imaginary) {this.imaginary = imaginary;}

    public ComplexNumber addition(ComplexNumber other){
        double newReal = this.getReal() + other.getReal();
        double newImaginary = this.getImaginary() + other.getImaginary();
        return new ComplexNumber(newReal , newImaginary);
    }
    public ComplexNumber subtract(ComplexNumber other){
        double newReal = this.getReal() - other.getReal();
        double newImaginary = this.getImaginary() - other.getImaginary();
        return new ComplexNumber(newReal , newImaginary);
    }
    public ComplexNumber multiplication(ComplexNumber other){
        double newReal = (this.getReal() * other.getReal()) - (this.getImaginary() * other.getImaginary());
        double newImaginary = (this.getReal() * other.getImaginary() + (this.getImaginary()) * other.getReal());
        return new ComplexNumber(newReal,newImaginary);
    }
    public ComplexNumber division(ComplexNumber other){
        double denominator = (other.getReal() * other.getReal()) + (other.getImaginary() *other.getImaginary());
        if(denominator == 0){
            throw new ArithmeticException("denominator can not be zero");
        }
        double newReal = (this.getReal() * other.getReal() + this.getImaginary() * other.getImaginary()) / denominator;
        double newImaginary = (this.getImaginary() * other.getReal() - this.getReal() * other.getImaginary()) / denominator;
        return new ComplexNumber(newReal,newImaginary);

    }

    @Override
    public String toString(){
        return getReal() + " + " + getImaginary() + "i";
    }
}