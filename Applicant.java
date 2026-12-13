public class Applicant {

// Attributes
    private String first;
    private double salary;
    private double deposit;
    private double monthlyDebts;

// Constructor
    public Applicant(String first, double salary, double deposit, double monthlyDebts) {
        this.first = first;
        this.salary = salary;
        this.deposit = deposit;
        this.monthlyDebts = monthlyDebts;

    }

 // Getters
    public String getFirst() {
        return this.first;
    }
    public double getSalary() {
        return this.salary;
    }
    public double getDeposit() {
        return this.deposit;
    }
    public double getMonthlyDebts() {
        return this.monthlyDebts;
    }

 // Setters
    public void setFirst(String first) {
        this.first = first;
    }
    public void setSalary(double salary) {
        this.salary = salary;
    }
    public void setDeposit(double deposit) {
        this.deposit = deposit;
    }
    public void setMonthlyDebts(double monthlyDebts) {
        this.monthlyDebts = monthlyDebts;
    }

// Calculate the applicants max borrowing capacity(M3)
    public double calculateBorrowingCapacity() {
        return this.salary * 4.5;
    }

 // toString()
    public String toString() {
        return "Applicant: " + first
        + ", Salary: £" + salary
        + ", Deposit: £" + deposit
        + ", Monthly Debts: £" + monthlyDebts;
    }



}
