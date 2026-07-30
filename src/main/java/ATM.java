import java.util.Scanner;

public class ATM {
    private Account account;
    private Scanner scanner = new Scanner(System.in);

    public ATM(Account account) {
        this.account = account;
    }

    public void start() {
        boolean isRunning = true;
        System.out.println("Welcome to the Java ATM!");

        while (isRunning) {
            System.out.println("\n1. Check Balance\n2. Deposit\n3. Withdraw\n4. Exit");
            System.out.print("Choose an option: ");
            int choice = scanner.nextInt();

            if (choice == 1) {
                System.out.println("Your balance is: $" + account.getBalance());
            } else if (choice == 2) {
                handleDeposit();
            } else if (choice == 3) {
                handleWithdrawal();
            } else if (choice == 4){
                isRunning = false;
                System.out.println("Thanks for using our ATM! Goodbye!");
            } else {
                System.out.println("Invalid option.");
            }
        }
    }

        private void handleDeposit () {
            System.out.println("Type an amount to deposit: ");
            double amount = scanner.nextDouble();
            account.deposit(amount);
            System.out.println("Your new balance is: $" + account.getBalance());
        }

        private void handleWithdrawal () {
            System.out.println("Type an amount to withdraw: ");
            double amount = scanner.nextDouble();
            if (account.withdraw(amount)) {
                System.out.println("Your new balance is: $" + account.getBalance());
            } else {
                System.out.println("You don't have enough balance!");
        }
    }
}

