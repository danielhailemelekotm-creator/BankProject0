public class FixedDepositAccount extends Account {

    private int years;

    public FixedDepositAccount(Customer customer, double balance, int years) {
        super(customer, balance);   // super()
        this.years = years;
    }

    @Override
    public void showDetails() {
        super.showDetails();
        System.out.println("Years: " + years);
    }
}