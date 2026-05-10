package ifCondition1_Programs;
import java.util.Scanner;

public class conditionsPositiveNegative {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        System.out.println();
        System.out.print("Enter number : ");
        int num = sc.nextInt();
        if (num >= 0)
            System.out.println(num+ " is positive number");
        else
            System.out.println(num+ " is negative number");
    }
}
