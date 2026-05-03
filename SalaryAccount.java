public class SalaryAccount extends Account {

    private String company;

    public SalaryAccount(Customer customer, double balance, String company) {
        super(customer, balance);   // implicit super() chain
        this.company = company;
    }

    @Override
    public void showDetails() {
        super.showDetails();
        System.out.println("Company: " + company);
    }

    // Static method (method hiding)
    public static void bankMessage() {
        System.out.println("Salary Account Bank Message");
    }
}