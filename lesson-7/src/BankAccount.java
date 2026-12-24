public class BankAccount {
    private String ownerName;
    private double balance;

    public BankAccount(String ownerName, double balance) {
        this.ownerName = ownerName;
        this.balance = balance;
    }

    public void deposit(double balance) {
        this.balance += balance;
        System.out.println("Deposited " + balance + " to " + this.ownerName);
    }

    public BankAccount compareWith(BankAccount bankAccount) {
        return this.balance > bankAccount.balance ? this : bankAccount;
    }

    public String toString() {
        return "Bank account of owner " + this.ownerName + " with the balance of " + this.balance;
    }
}
