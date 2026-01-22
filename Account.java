import java.io.Serializable; //The java.io.Serializable interface is a marker interface in Java that indicates a class's objects can be converted into a stream of bytes (serialized) and reconstructed later (deserialized). It is part of the java.io package and contains no methods to implement. 
import java.util.ArrayList;

public abstract class Account implements Serializable{

    protected int accountNumber;
    protected String holderName;
    protected double balance;
    protected ArrayList<String> transactions = new ArrayList<>();

    public Account(int accountNumber, String holderName, double balance) {
        this.accountNumber = accountNumber;
        this.holderName = holderName;
        this.balance = balance;
    }

    public int getAccountNumber() {
        return accountNumber;
    }

    public double getBalance() {
        return balance;
    }

    public abstract void calculateInterest();

    public void deposit(double amount) {
        balance += amount;
        transactions.add("Deposited: ₹" + amount);
    }

    public void withdraw(double amount) throws InsufficientBalanceException {
        if (amount > balance) {
            throw new InsufficientBalanceException("Insufficient Balance!");
        }
        balance -= amount;
        transactions.add("Withdrawn: ₹" + amount);
    }

    public void printTransactions() {
        for (String t : transactions) {
            System.out.println(t);
        }
    }
}
