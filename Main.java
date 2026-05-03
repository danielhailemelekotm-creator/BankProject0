public class Main {

    public static void main(String[] args) {

        Customer c1 = new Customer("Daniel");

        // Superclass reference
        Account acc1 = new FixedDepositAccount(c1, 5000, 3);
        acc1.deposit(1000);
        acc1.showDetails();

        System.out.println("----------------");

        SalaryAccount acc2 = new SalaryAccount(c1, 3000, "Tech Company");
        acc2.showDetails();

        System.out.println("----------------");

        // Static method (method hiding concept)
        SalaryAccount.bankMessage();

        // Final class usage
        BankInfo.info();
    }
}