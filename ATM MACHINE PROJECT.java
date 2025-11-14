import java.util.Scanner;

class ATM {
    private double balance;
    private int pin;

    public ATM(double balance, int pin) {
        this.balance = balance;
        this.pin = pin;
    }

    // PIN authentication
    public boolean validatePin(int enteredPin) {
        return this.pin == enteredPin;
    }

    // Check balance
    public double checkBalance() {
        return balance;
    }

    // Deposit
    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("Amount deposited successfully!");
        } else {
            System.out.println("Invalid amount!");
        }
    }

    // Withdraw
    public void withdraw(double amount) {
        if (amount > balance) {
            System.out.println("Insufficient balance!");
        } else if (amount <= 0) {
            System.out.println("Invalid amount!");
        } else {
            balance -= amount;
            System.out.println("Please collect your cash!");
        }
    }
}

public class ATMSimulation {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // ATM starts with balance = 5000 and PIN = 1234
        ATM atm = new ATM(5000, 1234);

        System.out.println("===== ATM MACHINE =====");
        System.out.print("Enter your PIN: ");
        int enteredPin = sc.nextInt();

        // Authentication
        if (!atm.validatePin(enteredPin)) {
            System.out.println("Incorrect PIN! Access denied.");
            return;
        }

        while (true) {
            System.out.println("\n===== ATM MENU =====");
            System.out.println("1. Check Balance");
            System.out.println("2. Deposit Money");
            System.out.println("3. Withdraw Money");
            System.out.println("4. Exit");
            System.out.print("Choose an option: ");
            int choice = sc.nextInt();

            switch (choice) {
                case 1 -> {
                    System.out.println("Your Balance: ₹" + atm.checkBalance());
                }
                case 2 -> {
                    System.out.print("Enter amount to deposit: ");
                    double amount = sc.nextDouble();
                    atm.deposit(amount);
                }
                case 3 -> {
                    System.out.print("Enter amount to withdraw: ");
                    double amount = sc.nextDouble();
                    atm.withdraw(amount);
                }
                case 4 -> {
                    System.out.println("Thank you for using the ATM!");
                    System.exit(0);
                }
                default -> {
                    System.out.println("Invalid choice! Try again.");
                }
            }
        }
    }
}