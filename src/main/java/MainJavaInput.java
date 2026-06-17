import java.util.Scanner;

public class MainJavaInput {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.print("enter your name and surname >>>>");
        String name = scan.nextLine();
        System.out.println("Your name is " + name);
        System.out.print("Enter your age >>>>>");
        int age = scan.nextInt();
        System.out.println("You are >>>>>" + age + " years old");
    }
}