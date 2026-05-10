package ifCondition1_Programs;
import java.util.Scanner;

public class age5Input {
    public static void main(String[] args) {
        Scanner object = new Scanner(System.in);
        System.out.print("enter 1st age : ");
        int age1 = object.nextInt();
        System.out.print("enter 2nd age : ");
        int age2 = object.nextInt();
        System.out.print("enter 3rd age : ");
        int age3 = object.nextInt();
        System.out.print("enter 4th age : ");
        int age4 = object.nextInt();
        System.out.print("enter 5th age : ");
        int age5 = object.nextInt();
        if (age1 > age2) {
            if (age1 > age3) 
                if (age1 > age4) 
                    if (age1 > age5) 
                        System.out.println("1st age is greater");
        }
        if (age2 > age1) {
            if (age2 > age3) 
                if (age2 > age4) 
                    if (age2 > age5) 
                        System.out.println("2nd age is greater");
        }
        if (age3 > age1) {
            if (age3 > age2) 
                if (age3 > age4) 
                    if (age3 > age5) 
                        System.out.println("3rd age is greater");
        }
        if (age4 > age1) {
            if (age4 > age2) 
                if (age4 > age3) 
                    if (age4 > age5) 
                        System.out.println("4th age is greater");
        }
        if (age5 > age1) {
            if (age5 > age2) 
                if (age5 > age3) 
                    if (age5 > age4) 
                        System.out.println("5th age is greater");
        }
    }

}
