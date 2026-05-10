package ifCondition1_Programs;
import java.util.Scanner;
public class conditionTestOperator{
public static void main(String args[]){
Scanner scan = new Scanner(System.in);
System.out.print("enter two values : ");
int num1 = scan.nextInt();
int num2 = scan.nextInt();
System.out.print("enter operator : ");
char operator = scan.next().charAt(0);
if(operator == '+'){
System.out.println("Addition : " + (num1+num2));
}
else if(operator == '-'){
System.out.println("Subtraction : " + (num1-num2));
}
else if(operator == '*' || operator == 'x' || operator == 'X' || operator == '.'){
System.out.println("multiplication : " + (num1*num2));
}
else if(operator == '/'){
System.out.println("division : " + (num1/num2));
}
else if(operator == '%'){
System.out.println("remainder : " + (num1%num2));
}
else{
System.out.println("invalid operator");
}

}
}