package ifCondition1_Programs;
import java.util.Scanner;

public class conditionOperator {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        System.out.print(
                "1.Plus operator(+)\n2.Minus operator(-)\n3.Multiply operator(*,x,X)\n4.Divide operator(/)\n5.Remainder opertor(%)\n\nPlease select your favorite operator from above given list\n\n");
        System.out.print("enter operator : ");
        char ch = sc.next().charAt(0);
        System.out.println("\nThankyou...!\n");
            System.out.print("enter 1st value : ");
            int a = sc.nextInt();
            System.out.print("enter 2nd value : ");
            int b = sc.nextInt();
            if (ch == '+') {
                System.out.println("Addition : " + (a + b));
            } else if (ch == '-') {
                System.out.println("Subtraction : " + (a - b));
            } else if (ch == '*' || ch == 'x' || ch == 'X') {
                System.out.println("multiplication : " + (a * b));
            } else if (ch == '/') {
                System.out.println("division : " + (a / b));
            } else if (ch == '%') {
                System.out.println("Remainder : " + (a % b));
            } else {
                System.out.println("Invalid operator");
            }
        
    }

}
