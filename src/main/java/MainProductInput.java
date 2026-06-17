import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;

public class MainProductInput {
    public static void main(String[] args) {
        InputStreamReader is = new InputStreamReader(System.in);
        BufferedReader scan = new BufferedReader(is);
        ArrayList<Product> products = new ArrayList<>();

        try {
            System.out.print("How many products? >>>>");
            int count = Integer.parseInt(scan.readLine());

            for (int i = 0; i < count; i++) {
                System.out.print("Enter name >>>>");
                String name = scan.readLine();
                System.out.print("Enter code >>>>");
                int code = Integer.parseInt(scan.readLine());
                System.out.print("Enter price >>>>");
                double price = Double.parseDouble(scan.readLine());

                Product p = new Product(name, code, price);
                products.add(p);
            }
        } catch (IOException e) {
            System.out.println(e.getMessage());
        }

        printLists(products);
    }

    private static void printLists(ArrayList<Product> products) {
        for (Product p : products) {
            System.out.println(p);
        }
    }
}