import java.util.Scanner;

public class ATM {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        double balance = 1000.0;
        boolean isRunning = true;

        System.out.println("Welcome to the Java ATM!");

        while(isRunning) {
            System.out.println("\n1. Check Balance\n2. Deposit\n3. Withdraw\n4. Exit");
            System.out.print("Choose an option: ");

            int choice = scanner.nextInt();

            if (choice == 1) {
                System.out.println(balance);
            } else if (choice == 2) {
                System.out.println("Type an amount to deposit.");
                double deposit = scanner.nextDouble();
                balance = balance + deposit;
            } else if (choice == 3) {
                System.out.println("Type an amount to withdraw.");
                double withdraw = scanner.nextDouble();
                if (withdraw <= balance) {
                    balance = balance - withdraw;
                    System.out.println("Your new balance is: " + balance);
                } else {
                    System.out.println("You don't have enough balance!");
                }
            } else {
                isRunning = false;
            }
        }

        System.out.println("Thanks for using our ATM! Goodbye!");
        scanner.close();
        }
    }

