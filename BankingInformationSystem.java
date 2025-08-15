// BankingInformationSystem.java
import java.util.*;

class Customer {
    String name;
    String accountNumber;
    double balance;

    Customer(String name, String accountNumber, double balance) {
        this.name = name;
        this.accountNumber = accountNumber;
        this.balance = balance;
    }
}

public class BankingInformationSystem {
    static Scanner sc = new Scanner(System.in);
    static HashMap<String, Customer> customers = new HashMap<>();

    public static void main(String[] args) {
        while (true) {
            System.out.println("\n=== Banking Information System ===");
            System.out.println("1. Create Account");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. Check Balance");
            System.out.println("5. Loan Request");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");
            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1 -> createAccount();
                case 2 -> deposit();
                case 3 -> withdraw();
                case 4 -> checkBalance();
                case 5 -> loanRequest();
                case 6 -> {
                    System.out.println("Thank you for using the system!");
                    return;
                }
                default -> System.out.println("Invalid choice, please try again.");
            }
        }
    }

    static void createAccount() {
        System.out.print("Enter name: ");
        String name = sc.nextLine();
        System.out.print("Enter account number: ");
        String accNo = sc.nextLine();
        System.out.print("Enter initial deposit: ");
        double amount = sc.nextDouble();
        customers.put(accNo, new Customer(name, accNo, amount));
        System.out.println("Account created successfully!");
    }

    static void deposit() {
        System.out.print("Enter account number: ");
        String accNo = sc.nextLine();
        if (customers.containsKey(accNo)) {
            System.out.print("Enter deposit amount: ");
            double amount = sc.nextDouble();
            customers.get(accNo).balance += amount;
            System.out.println("Deposit successful!");
        } else {
            System.out.println("Account not found.");
        }
    }

    static void withdraw() {
        System.out.print("Enter account number: ");
        String accNo = sc.nextLine();
        if (customers.containsKey(accNo)) {
            System.out.print("Enter withdrawal amount: ");
            double amount = sc.nextDouble();
            if (amount <= customers.get(accNo).balance) {
                customers.get(accNo).balance -= amount;
                System.out.println("Withdrawal successful!");
            } else {
                System.out.println("Insufficient balance.");
            }
        } else {
            System.out.println("Account not found.");
        }
    }

    static void checkBalance() {
        System.out.print("Enter account number: ");
        String accNo = sc.nextLine();
        if (customers.containsKey(accNo)) {
            System.out.println("Balance: " + customers.get(accNo).balance);
        } else {
            System.out.println("Account not found.");
        }
    }

    static void loanRequest() {
        System.out.print("Enter account number: ");
        String accNo = sc.nextLine();
        if (customers.containsKey(accNo)) {
            System.out.print("Enter loan amount: ");
            double loanAmount = sc.nextDouble();
            System.out.println("Loan request of " + loanAmount + " submitted for review.");
        } else {
            System.out.println("Account not found.");
        }
    }
}
