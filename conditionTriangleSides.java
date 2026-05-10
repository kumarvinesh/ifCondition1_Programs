package ifCondition1_Programs;
import java.util.Scanner;

public class conditionTriangleSides {
    public static void main(String args[]) {
        Scanner triangle = new Scanner(System.in);
        System.out.print("enter 1st side of triangle : ");
        int side1 = triangle.nextInt();
        System.out.print("enter 2nd side of triangle : ");
        int side2 = triangle.nextInt();
        System.out.print("enter 3rd side of triangle : ");
        int side3 = triangle.nextInt();
        if (side1 == side2){
            if (side2 == side3){
                System.out.println("Equilateral triangle");
            }
        }
        if (side1 == side2 || side2 == side3 || side1 == side3){
            System.out.println("Isosceles Triangle");
        }
        else if (side1 != side2 && side3 != side2){
            System.out.println("Scalene Triangle");
        }

    }

}
