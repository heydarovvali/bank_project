package bank_application_demo;

public class Customer {
    private int id;
    private String name;
    private double balance;

    public Customer(int id, String name) {
        this.id = id;
        this.name = name;
        this.balance = 0.0;
    }

    public int getId(){
        return id;
    }
    public String getName(){
        return name;
    }
    public double getBalance(){
        return balance;
    }

    public void deposit(double amount){
        this.balance += amount;
    }
    public boolean withdraw(double amount){
        if (amount<=balance){
            this.balance -= amount;
            return true;
        }
        return false;
    }

    @Override
    public String toString() {
        return "ID: " + id + " | Name: " + name + " | Balance: " + balance;
    }
}
