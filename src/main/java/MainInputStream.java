import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class MainInputStream {
    public static void main(String[] args) {
        InputStreamReader is = new InputStreamReader(System.in);
        BufferedReader scan = new BufferedReader(is);
        System.out.print("Enter your name >>>>");
        String name = null;
        try {
            name = scan.readLine();
        } catch (IOException e) {
            System.out.println(e.getMessage());
        }
        System.out.println("Your name is " + name);
    }
}
