package ifCondition1_Programs;
import java.util.*;

public class ConditionalSelection {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("1.Addition\n2.Subtraction\n3.Multiplication\n4.Division\n5.Remainder\n\nEnter Selection : ");
        int selection = sc.nextInt();
        if (selection == 1) {
            System.out.print("Enter 1st value : ");
            int num1 = sc.nextInt();
            System.out.print("Enter 2nd value : ");
            int num2 = sc.nextInt();
            System.out.println("Addition is : " + (num1 + num2));
        }
        if (selection == 2) {
            System.out.print("Enter 1st value : ");
            int num1 = sc.nextInt();
            System.out.print("Enter 2nd value : ");
            int num2 = sc.nextInt();
            System.out.println("Subtraction is : " + (num1 - num2));
        }
        if (selection == 3) {
            System.out.print("Enter 1st value : ");
            int num1 = sc.nextInt();
            System.out.print("Enter 2nd value : ");
            int num2 = sc.nextInt();
            System.out.println("Multiplication is : " + (num1 * num2));
        }
        if (selection == 4) {
            System.out.print("Enter 1st value : ");
            int num1 = sc.nextInt();
            System.out.print("Enter 2nd value : ");
            int num2 = sc.nextInt();
            System.out.println("Division is : " + (num1 / num2));
        }
        if (selection == 5) {
            System.out.print("Enter 1st value : ");
            int num1 = sc.nextInt();
            System.out.print("Enter 2nd value : ");
            int num2 = sc.nextInt();
            System.out.println("Remainder is : " + (num1 % num2));
        }
        if (selection > 5) {
            System.out.println("Invalid Selection");
        }
        if (selection <= 0) {
            System.out.println("Invalid Selection");
        }
    }
}