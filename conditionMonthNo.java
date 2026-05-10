package ifCondition1_Programs;
import java.util.*;
public class conditionMonthNo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("enter month number : ");
        int month = sc.nextInt();
        if (month == 11 || month == 12 || month == 1) {
            System.out.println("winter season");
        } else if (month == 2 || month == 3 || month == 4) {
            System.out.println("spring season");
        } else if (month == 5 || month == 6 || month == 7) {
            System.out.println("summer season");
        } else if (month == 8 || month == 9 || month == 10) {
            System.out.println("Autumn season");
        } else {
            System.out.println("invalid month number");
        }
    }
}
