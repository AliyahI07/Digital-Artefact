public class Applicant {

    private String first;
    private double salary;
    private double deposit;
    private double monthlyDebts;

    public Applicant(String first, double salary, double deposit, double monthlyDebts) {
        this.first = first;
        this.salary = salary;
        this.deposit = deposit;
        this.monthlyDebts = monthlyDebts;

    }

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


    public String toString() {
        return "Applicant: " + first
        + ", Salary: £" + salary
        + ", Deposit: £" + deposit
        + ", Monthly Debts: £" + monthlyDebts;
    }



}
