
import java.util.*;

// TOPIC: CONDITIONAL STATEMENTS
// Tags: #IfElse #TernaryOperator #Switch

public class ConditionalStatements {
    public static void main(String args[]) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter your overall marks out of 100: ");
        float marks = sc.nextFloat();

        // Validate marks
        if (marks < 0 || marks > 100) {
            System.out.println("Invalid marks.");
        } else if (marks >= 90) {
            System.out.println("Outstanding " +
                    (marks - 33) + " more than passing marks");
        } else if (marks >= 33) {
            System.out.println("Excellent " +
                    (marks - 33) + " more than passing marks");
        } else {
            System.out.println("Oh! You failed by " +
                    (33 - marks) + " marks");
        }

        // Ternary operator: shorthand for if-else
        String remark = (marks < 0 || marks > 100) ? "Invalid"
                : (marks >= 90) ? "Outstanding" : (marks >= 33) ? "Excellent" : "Fail";

        System.out.println(remark);

        // Switch statement with integer
        int number = 2;

        switch (number) {
            case 1:
                System.out.println("Samosa");
                break;
            case 2:
                System.out.println("Burger");
                break;
            case 3:
                System.out.println("Mango milk shake");
                break;
            default:
                System.out.println("Invalid choice");
        }

        // Switch statement with character
        char ch = 'a';

        switch (ch) {
            case 'a':
                System.out.println("Samosa");
                break;
            case 'b':
                System.out.println("Burger");
                break;
            case 'c':
                System.out.println("Mango milk shake");
                break;
            default:
                System.out.println("Invalid choice");
        }

        sc.close();
    }
}
