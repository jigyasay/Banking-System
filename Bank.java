import java.io.*;
import java.util.HashMap;

public class Bank {
    private HashMap<Integer, Account> accounts = new HashMap<>();

    public void addAccount(Account account) {
        accounts.put(account.getAccountNumber(), account);
    }

    public Account getAccount(int accNo) {
        return accounts.get(accNo);
    }

    public void transfer(int fromAcc, int toAcc, double amount)
            throws InsufficientBalanceException {
        Account sender = accounts.get(fromAcc);
        Account receiver = accounts.get(toAcc);

        sender.withdraw(amount);
        receiver.deposit(amount);

        sender.transactions.add(Transaction.log("Transferred ₹" + amount + " to " + toAcc));
        receiver.transactions.add(Transaction.log("Received ₹" + amount + " from " + fromAcc));
    }

    public void saveData() throws IOException {
        ObjectOutputStream oos = new ObjectOutputStream(
                new FileOutputStream("bank_data.dat"));
        oos.writeObject(accounts);
        oos.close();
    }

    public void loadData() throws IOException, ClassNotFoundException {
        File file = new File("bank_data.dat");
        if (!file.exists()) return;

        ObjectInputStream ois = new ObjectInputStream(
                new FileInputStream(file));
        accounts = (HashMap<Integer, Account>) ois.readObject();
        ois.close();
    }
}
