package ifCondition1_Programs;
import java.util.Scanner;

public class conditionCalculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print(
                "1.Addition\n2.Subtraction\n3.Multiplication\n4.Division\n5.Remainder\n\nPlease select your choice from above given list");
                System.out.print("\n\nEnter your choice : ");
        int selection = sc.nextInt();
        if (selection >= 1 && selection <= 5) {
            System.out.print("Enter 1st value : ");
            int num1 = sc.nextInt();
            System.out.print("Enter 2nd value : ");
            int num2 = sc.nextInt();
            if (selection == 1) {
                System.out.println("Addition : " + (num1 + num2));
            }
            if (selection == 2) {
                System.out.println("Subtraction : " + (num1 - num2));
            }
            if (selection == 3) {
                System.out.println("Multiplication : " + (num1 * num2));
            }
            if (selection == 4) {
                System.out.println("Division : " + (num1 / num2));
            }
            if (selection == 5) {
                System.out.println("Remainder : " + (num1 % num2));
            }
        } 
        else {
            System.out.println("Invalid choice ");
        }
    }

}
