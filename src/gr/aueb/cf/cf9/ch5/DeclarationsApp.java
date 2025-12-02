package gr.aueb.cf.cf9.ch5;

/**
 * Demo of Declarations
 * @author Nev3rM1nd
 * @version 1.0
 */
public class DeclarationsApp {
    public static void main(String[] args) {
        float myFloat = 12.345f;
        double myDouble = 12.3456789;
        final double PI = 3.14159265358979323846;
        final float LIGHT_SPEED = 2.99792458f;

        System.out.printf("myFloat = %.2f, myDouble = %f%n", myFloat, myDouble);
    }
}
