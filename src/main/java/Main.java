public class Main {
    public static void main(String[] args) {
        Account userAccount = new Account(1000);
        ATM atm = new ATM(userAccount);
        atm.start();
    }
}
