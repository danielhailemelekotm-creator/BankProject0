public class Account {

    protected Customer customer;   // protected access
    protected double balance;

    public Account(Customer customer, double balance) {
        this.customer = customer;
        this.balance = balance;
    }

    public void deposit(double amount) {
        balance += amount;
    }

    public void showDetails() {
        customer.showCustomer();
        System.out.println("Balance: " + balance);
    }

    public final void rules() {   // final method
        System.out.println("Bank rules are fixed.");
    }
}