package gr.aueb.cf.cf9.review.mid_level;

/**
 *
 * @author Nev3rM1nd
 * @version 1.0
 */
public class StrConCat {

    public static void main(String[] args) {
        String name = "Alice";
        int age = 40;
        String message = message(name, age);
        System.out.println(message);
    }

    public static String message(String name, int age) {
        return "Hello my name is" + name + "and I am" + age + "years old";
    }
}
