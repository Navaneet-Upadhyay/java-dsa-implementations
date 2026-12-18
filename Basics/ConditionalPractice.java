import java.util.Scanner;

// TOPIC: CONDITIONAL STATEMENT PRACTICE
// Tags: #EvenOdd #LargestNumber #Calculator #Switch #LeapYear

public class ConditionalPractice {
    public static void main(String[] args) {

        try (Scanner sc = new Scanner(System.in)) {

            // Even or odd.
            System.out.println("Enter a number:");
            int n = sc.nextInt();

            if (n % 2 == 0) {
                System.out.println(n + " is even.");
            } else {
                System.out.println(n + " is odd.");
            }

            // Tax calculation.
            System.out.println("Enter your annual income:");
            double income = sc.nextDouble();

            if (income < 0) {
                System.out.println("Invalid income.");
            } else if (income <= 500000) {
                System.out.println("You have to pay 0 tax.");
            } else if (income <= 1000000) {
                System.out.println("Tax: " + (income * 0.20));
            } else {
                System.out.println("Tax: " + (income * 0.30));
            }

            // Largest among three numbers.
            System.out.println("Enter three numbers:");
            float a = sc.nextFloat();
            float b = sc.nextFloat();
            float c = sc.nextFloat();

            float largest = Math.max(a, Math.max(b, c));
            System.out.println("Largest number: " + largest);

            // Calculator using switch.
            System.out.println("Enter operator (+, -, *, /, %):");
            char operator = sc.next().charAt(0);

            System.out.println("Enter two operands:");
            double x = sc.nextDouble();
            double y = sc.nextDouble();

            switch (operator) {
                case '+':
                    System.out.println(x + y);
                    break;
                case '-':
                    System.out.println(x - y);
                    break;
                case '*':
                    System.out.println(x * y);
                    break;
                case '/':
                    if (y == 0) {
                        System.out.println("Cannot divide by zero.");
                    } else {
                        System.out.println(x / y);
                    }
                    break;
                case '%':
                    if (y == 0) {
                        System.out.println("Cannot calculate remainder with zero.");
                    } else {
                        System.out.println(x % y);
                    }
                    break;
                default:
                    System.out.println("Invalid operator.");
            }

            // Week number.
            System.out.println("Enter week number (1-7):");
            int week = sc.nextInt();

            switch (week) {
                case 1:
                    System.out.println("Monday");
                    break;
                case 2:
                    System.out.println("Tuesday");
                    break;
                case 3:
                    System.out.println("Wednesday");
                    break;
                case 4:
                    System.out.println("Thursday");
                    break;
                case 5:
                    System.out.println("Friday");
                    break;
                case 6:
                    System.out.println("Saturday");
                    break;
                case 7:
                    System.out.println("Sunday");
                    break;
                default:
                    System.out.println("Invalid week number.");
            }

            // Leap year.
            System.out.println("Enter a year:");
            int year = sc.nextInt();

            if (year > 0 && year % 4 == 0 &&
                    (year % 100 != 0 || year % 400 == 0)) {
                System.out.println(year + " is a leap year.");
            } else {
                System.out.println(year + " is not a leap year.");
            }
        }
    }
}