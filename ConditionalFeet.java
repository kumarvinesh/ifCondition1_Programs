package ifCondition1_Programs;
import java.util.*;

public class ConditionalFeet {
    public static void main(String[] args) {
        System.out.print("1.Feet to inches\n2.Inches to feet\n3.Kilo grams to grams\n4.Grams to kilo gram\n\nEnter your choice : ");
        Scanner sc = new Scanner(System.in);
        int choice = sc.nextInt();
        if (choice == 1) {
            System.out.print("enter feet : ");
            int feet = sc.nextInt();
            int inches = feet * 12;
            System.out.println("inches : " + inches);
        }
        if (choice == 2) {
            System.out.print("enter inches : ");
            int inches = sc.nextInt();
            int feet = inches / 12;
            System.out.println("feet : " + feet);
        }
        if (choice == 3) {
            System.out.print("Enter kilo grams : ");
            int kilo_grams = sc.nextInt();
            int grams = kilo_grams * 1000;
            System.out.println("Grams : " + grams);
        }
        if (choice == 4) {
            System.out.print("Enter grams : ");
            int grams = sc.nextInt();
            int kilo_grams = grams / 1000;
            System.out.println("Kilo grams : " + kilo_grams);
        }
        if (choice > 4) {
            System.out.println("Invalid choice");
        }
        if (choice <= 0) {
            System.out.println("Invalid choice");
        }
    }
}
