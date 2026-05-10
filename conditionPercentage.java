package ifCondition1_Programs;
import java.util.Scanner;

public class conditionPercentage {
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    System.out.print("Enter percentage : ");
    int percentage = sc.nextInt();
    if (percentage >= 90) {
      if (percentage <= 100) {
        System.out.println("A-1 Grade");
      }
    }
    if (percentage >= 80) {
      if (percentage < 90) {
        System.out.println("A Grade");
      }
    }
    if (percentage >= 70) {
      if (percentage < 80) {
        System.out.println("B Grade");
      }
    }
    if (percentage >= 60) {
      if (percentage < 70) {
        System.out.println("C Grade");
      }
    }
    if (percentage >= 50) {
      if (percentage < 60) {
        System.out.println("D Grade");
      }
    }
    if (percentage >= 40) {
      if (percentage < 50) {
        System.out.println("E Grade");
      }
    }
    if (percentage < 40) {
      System.out.println("FAIL");
    } else if(percentage > 100)
    System.out.println("invalid input");
  }
}
