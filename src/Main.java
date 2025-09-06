public class Main {
    public static void main(String[] args){
        ComplexNumber c1 = new ComplexNumber(3,4);
        ComplexNumber c2 = new ComplexNumber(2,1);

        System.out.println("Complex Number c1 = " +c1);
        System.out.println("Complex Number c2 = " +c2);

        System.out.println("\nOPERATIONS PERFORMED ARE: ");

        System.out.println("\nAddition = " +c1.addition(c2));
        System.out.println("Subtraction = " +c1.subtract(c2));
        System.out.println("Multiplication = " +c1.multiplication(c2));
        System.out.println("Division = " +c1.division(c2));
    }
}