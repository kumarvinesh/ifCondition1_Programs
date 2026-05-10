package ifCondition1_Programs;
import java.util.Scanner;

public class conditionAlphabet {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Alphabetic letter : ");
        char ch = sc.next().charAt(0);
        if (ch == 'a' || ch == 'A') {
            System.out.println("A for apple");
        } 
        else if (ch == 'b' || ch == 'B') {
            System.out.println("B for bat");
        }
        else if (ch == 'c' || ch == 'C') {
            System.out.println("C for cat");
        }
        else if (ch == 'd' || ch == 'D') {
            System.out.println("D for dog");
        } 
        else if (ch == 'e' || ch == 'E') {
            System.out.println("E for elephant");
        }
        else if (ch == 'f' || ch == 'F') {
            System.out.println("F for flag");
        } 
        else if (ch == 'g' || ch == 'G') {
            System.out.println("G for goat");
        }
        else if (ch == 'h' || ch == 'H') {
            System.out.println("H for hello");
        } 
        else if (ch == 'i' || ch == 'I') {
            System.out.println("I for ice");
        } 
        else if (ch == 'j' || ch == 'J') {
            System.out.println("J for jug");
        } 
        else if (ch == 'k' || ch == 'K') {
            System.out.println("K for kite");
        } 
        else if (ch == 'l' || ch == 'L') {
            System.out.println("L for lamp");
        } 
        else if (ch == 'm' || ch == 'M') {
            System.out.println("M for mobile");
        } 
        else if (ch == 'n' || ch == 'N') {
            System.out.println("N for narrow");
        } 
        else if (ch == 'o' || ch == 'O') {
            System.out.println("O for oracle");
        } 
        else if (ch == 'p' || ch == 'P') {
            System.out.println("P for Pakistan");
        } 
        else if (ch == 'q' || ch == 'Q') {
            System.out.println("Q for queen");
        } 
        else if (ch == 'r' || ch == 'R') {
            System.out.println("R for royal");
        } 
        else if (ch == 's' || ch == 'S') {
            System.out.println("S for switch");
        } 
        else if (ch == 't' || ch == 'T') {
            System.out.println("T for town");
        } 
        else if (ch == 'u' || ch == 'U') {
            System.out.println("U for unit");
        } 
        else if (ch == 'v' || ch == 'V') {
            System.out.println("V for Vinesh");
        } 
        else if (ch == 'w' || ch == 'W') {
            System.out.println("W for wow");
        } 
        else if (ch == 'x' || ch == 'X') {
            System.out.println("X for x-ray");
        } 
        else if (ch == 'y' || ch == 'Y') {
            System.out.println("Y for yellow");
        } 
        else if (ch == 'z' || ch == 'Z') {
            System.out.println("Z for zoo");
        } 
        else {
            System.out.println("Invalid input, please enter alphabetic letter");
        }
    }
}
