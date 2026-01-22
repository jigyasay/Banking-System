import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);
        Bank bank = new Bank();
        bank.loadData();

        while (true) {
            System.out.println("\n1.Create Account\n2.Deposit\n3.Withdraw\n4.Transfer\n5.Balance\n6.Transactions\n7.Exit");
            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Account No: ");
                    int acc = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Name: ");
                    String name = sc.nextLine();
                    System.out.print("Initial Balance: ");
                    double bal = sc.nextDouble();

                    bank.addAccount(new SavingsAccount(acc, name, bal));
                    break;

                case 2:
                    System.out.print("Account No: ");
                    bank.getAccount(sc.nextInt()).deposit(sc.nextDouble());
                    break;

                case 3:
                    System.out.print("Account No: ");
                    bank.getAccount(sc.nextInt()).withdraw(sc.nextDouble());
                    break;

                case 4:
                    bank.transfer(sc.nextInt(), sc.nextInt(), sc.nextDouble());
                    break;

                case 5:
                    System.out.println(bank.getAccount(sc.nextInt()).getBalance());
                    break;

                case 6:
                    bank.getAccount(sc.nextInt()).printTransactions();
                    break;

                case 7:
                    bank.saveData();
                    System.out.println("Data Saved. Exiting...");
                    return;
            }
        }
    }
}
