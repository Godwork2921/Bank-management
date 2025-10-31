
package bankaccountmanagementsystem;
import java.util.*;

public class BankAccountManagementSystem {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Map<String, Account> accounts = new HashMap<>();
        List<Transaction> transactions = new ArrayList<>();

        accounts.put("SA123", new SavingsAccount("SA123", "Alice", 1000));
        accounts.put("CA456", new CheckingAccount("CA456", "Bob", 500));

        int choice;
        do {
            System.out.println("\n===== Bank Menu =====");
            System.out.println("1. Deposit");
            System.out.println("2. Withdraw");
            System.out.println("3. Calculate Interest");
            System.out.println("4. Display Account Details");
            System.out.println("5. Show Transactions");
            System.out.println("6. Add Account");
            System.out.println("7. Delete Account");
            System.out.println("8. Update Account Holder Name");
            System.out.println("0. Exit");
            System.out.print("Enter your choice: ");

            try {
                choice = scanner.nextInt();
                scanner.nextLine();

                switch (choice) {
                    case 1 -> {
                        System.out.print("Enter account number: ");
                        String accNo = scanner.nextLine();
                        Account acc = getAccount(accounts, accNo);
                        System.out.print("Enter deposit amount: ");
                        double amount = scanner.nextDouble();
                        acc.deposit(amount);
                        transactions.add(new Transaction("Deposit", amount));
                    }
                    case 2 -> {
                        System.out.print("Enter account number: ");
                        String accNo = scanner.nextLine();
                        Account acc = getAccount(accounts, accNo);
                        System.out.print("Enter withdrawal amount: ");
                        double amount = scanner.nextDouble();
                        acc.withdraw(amount);
                        transactions.add(new Transaction("Withdraw", amount));
                    }
                    case 3 -> {
                        System.out.print("Enter account number: ");
                        String accNo = scanner.nextLine();
                        Account acc = getAccount(accounts, accNo);
                        acc.calculateInterest();
                    }
                    case 4 -> {
                        for (Account a : accounts.values()) {
                            a.displayAccountDetails();
                        }
                    }
                    case 5 -> {
                        for (Transaction t : transactions) {
                            t.printTransaction();
                        }
                    }
                    case 6 -> {
                        System.out.print("Enter account type (savings/checking): ");
                        String type = scanner.nextLine();
                        System.out.print("Enter account number: ");
                        String accNo = scanner.nextLine();
                        System.out.print("Enter holder name: ");
                        String holder = scanner.nextLine();
                        System.out.println("Enter your age");
                        int age = scanner.nextInt();
                        System.out.print("Enter initial balance: ");
                        double initBalance = scanner.nextDouble();
                        if (type.equalsIgnoreCase("savings")) {
                            accounts.put(accNo, new SavingsAccount(accNo, holder, initBalance));
                        } else if (type.equalsIgnoreCase("checking")) {
                            accounts.put(accNo, new CheckingAccount(accNo, holder, initBalance));
                        } else {
                            System.out.println("Invalid account type.");
                        }
                    }
                    case 7 -> {
                        System.out.print("Enter account number to delete: ");
                        String accNo = scanner.nextLine();
                        if (accounts.remove(accNo) != null) {
                            System.out.println("Account deleted successfully.");
                        } else {
                            throw new AccountNotFoundException("Account not found: " + accNo);
                        }
                    }
                    case 8 -> {
                        System.out.print("Enter account number to update: ");
                        String accNo = scanner.nextLine();
                        Account acc = getAccount(accounts, accNo);
                        System.out.print("Enter new holder name: ");
                        String newName = scanner.nextLine();
                        acc.setAccountHolderName(newName);
                        System.out.println("Account holder name updated.");
                    }
                    case 0 -> System.out.println("Exiting...");
                    default -> System.out.println("Invalid choice.");
                }
            } catch (InputMismatchException e) {
                System.out.println("Invalid input. Please enter numbers only.");
                scanner.nextLine();
                choice = -1;
            } catch (IllegalArgumentException | AccountNotFoundException e) {
                System.out.println("Error: " + e.getMessage());
                choice = -1;
            }
        } while (choice != 0);

        scanner.close();
    }

    private static Account getAccount(Map<String, Account> accounts, String accNo) throws AccountNotFoundException {
        Account acc = accounts.get(accNo);
        if (acc == null) {
            throw new AccountNotFoundException("Account not found: " + accNo);
        }
        return acc;
    }
}
