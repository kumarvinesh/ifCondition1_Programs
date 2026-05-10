package ifCondition1_Programs;
import java.util.*;
public class Conditions1{
public static void main(String args[]){
Scanner sc = new Scanner(System.in);
System.out.print("enter a number : ");
int num = sc.nextInt();
String value = (num%2 == 0)? "even number": "positive number";
System.out.println(value);
}
}