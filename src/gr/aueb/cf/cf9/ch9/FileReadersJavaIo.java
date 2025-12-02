package gr.aueb.cf.cf9.ch9;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.IOException;
import java.nio.charset.StandardCharsets;

/**
 *
 * @author Nev3rM1nd
 * @version 1.0
 */
public class FileReadersJavaIo {
    public static void main(String[] args) {

    }

    //Scanner is useful reading primitive types and Strings.

    public static void fileReader(String file) throws IOException {
        try (FileReader fr = new FileReader(file)) {
            int bytesRead = 0;

            while ((bytesRead = fr.read()) != -1) {
                System.out.println((char) bytesRead);
            }
        }catch (IOException e) {
            e.printStackTrace();
            throw e;
        }
    }
    public static void bufferedReader(String file) throws  IOException {
        try (BufferedReader br = new BufferedReader(new FileReader(file,StandardCharsets.UTF_8))) {
            String line;
            while ((line = br.readLine()) != null) {
                System.out.println(line);
            }
        }catch (IOException e) {
            e.printStackTrace();
            throw e;
        }
    }
}
