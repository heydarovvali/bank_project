package bank_application_demo;

import java.io.File;

public class Main {
    public static void main(String[] args) {
        BankService bankService = new BankService();

        while (true){
            System.out.println("\n--- BANK SYSTEM ---");
            System.out.println("1. Register customer");
            System.out.println("2. View all customers");
            System.out.println("3. Deposit");
            System.out.println("4. Withdraw");
            System.out.println("5. Transfer");
            System.out.println("6. Exit");

            int choice = InputUtil.getInt("Choice: ");

            switch (choice) {
                case 1 ->{
                    String name = InputUtil.getString("Customer name: ");
                    Customer c  = bankService.registerCustomer(name);
                    FileLogger.log("Registered: " + c);
                    System.out.println("Customer registered with ID: " + c.getId());
                }
                case 2 ->{
                    for (Customer c : bankService.getAllCustomers()) {
                        System.out.println(c);
                    }
                }
                case 3 ->{
                    int id = InputUtil.getInt("Customer ID: ");
                    double amount = InputUtil.getDouble("Amount to deposit: ");
                    Customer c = bankService.getCustomer(id);
                    if (c != null) {
                        c.deposit(amount);
                        FileLogger.log("Deposited " + amount + " to " + c.getName());
                    } else System.out.println("Customer not found.");
                }
                case 4 ->{
                    int id = InputUtil.getInt("Customer ID: ");
                    double amount = InputUtil.getDouble("Amount to withdraw: ");
                    Customer c = bankService.getCustomer(id);
                    if (c != null && c.withdraw(amount)) {
                        FileLogger.log("Withdrawn " + amount + " from " + c.getName());
                    } else System.out.println("Withdrawal failed.");
                }
                case 5 ->{
                    int from = InputUtil.getInt("From customer ID: ");
                    int to = InputUtil.getInt("To customer ID: ");
                    double amount = InputUtil.getDouble("Amount to transfer: ");
                    boolean success = bankService.transfer(from, to, amount);
                    if (success) {
                        FileLogger.log("Transferred " + amount + " from ID " + from + " to ID " + to);
                        System.out.println("Transfer successful.");
                } else {
                        System.out.println("Transfer failed.");
                    }
            }
            case 6 ->{
                System.out.println("Goodbye!");
                return;
                }
                default -> System.out.println("Invalid choice.");
            }
        }
    }
}
