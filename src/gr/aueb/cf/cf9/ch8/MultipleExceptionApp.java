package gr.aueb.cf.cf9.ch8;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Scanner;

/**
 *
 * @author Nev3rM1nd
 * @version 1.0
 */
public class MultipleExceptionApp {
    public static void main(String[] args) {
        File file = new File("test.txt");
        char ch = ' ';

        try (Scanner scanner = new Scanner(file)) {
            ch = (char) System.in.read();
        }catch (FileNotFoundException e) {
            System.out.println("Foul not found");
            e.printStackTrace();
        }catch (IOException e) {
            System.out.println("char read error");
            e.printStackTrace();
        }catch (Exception e) {
            System.out.println("Something went wrong");
            e.printStackTrace();
        }
    }
}
