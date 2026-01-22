public class SavingsAccount extends Account {
        
    private static final double INTEREST_RATE = 0.04; //static means here that it only belongs to the classes not objects and "final" means value cannnot be changed

    public SavingsAccount(int accNo, String name, double balance) {
        super(accNo, name, balance); //super refers to the parent class object and it call s the constructor of account class
    }

    @Override //Tells Java: “I am overriding a parent class method”
    public void calculateInterest() {
        double interest = balance * INTEREST_RATE;
        balance += interest;
        transactions.add("Interest Added: ₹" + interest);
    }
}
