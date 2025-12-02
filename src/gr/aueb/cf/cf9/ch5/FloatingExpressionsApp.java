package gr.aueb.cf.cf9.ch5;

/**
 * Demo of floating expressions
 * @author Nev3rM1nd
 * @version 1.0
 */
public class FloatingExpressionsApp {
    public static void main(String[] args) {
        int intNum = 10;
        float floatNum = 10.5f;
        double doubleNum = 10.56789f;

        double result = 0.0;

        result = intNum + floatNum + doubleNum;     //Όλα μετατρέπονται στον μεγαλύτερο τύπο - auto widening

        System.out.println("Result is: " + result);
    }
}
