import java.io.*;
import java.util.ArrayList;

public class MainCompanyInput {
    public static void main(String[] args) {
        ArrayList<Employee> company = new ArrayList<>();
        InputStreamReader is = new InputStreamReader(System.in);
        BufferedReader scan = new BufferedReader(is);
        Employee emp = getEmployee();
        company.add(emp);
        while (true) {
            emp = getEmployee();
            company.add(emp);
            System.out.print("another employee ? yes or no>>>>>");
            String answer = null;
            try {
                answer = scan.readLine();
            } catch (IOException e) {
                System.out.println(e.getMessage());
            }
            if (answer.equalsIgnoreCase("no"))
                break;
        }
        printCompany(company);
    }

    private static Employee getEmployee() {
        InputStreamReader is = new InputStreamReader(System.in);
        BufferedReader scan = new BufferedReader(is);
        String name = null;
        int id = 0;
        String position = null;
        double salary = 0;
        try {
            System.out.print("Enter name >>>>");
            name = scan.readLine();
            System.out.print("Enter id >>>>");
            id = Integer.parseInt(scan.readLine());
            System.out.print("Enter position >>>>");
            position = scan.readLine();
            System.out.print("Enter salary >>>>");
            salary = Double.parseDouble(scan.readLine());
        } catch (IOException e) {
            System.out.println(e.getMessage());
        }
        return new Employee(name, id, position, salary);
    }

    private static void printCompany(ArrayList<Employee> company) {
        for (Employee e : company) {
            System.out.println(e);
        }
    }
}
