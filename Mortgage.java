public class Mortgage {

 // Attributes
    private double propertyPrice;
    private int mortgageTerm;

 // Constructor
    public Mortgage(double propertyPrice, int mortgageTerm) {
        this.propertyPrice = propertyPrice;
        this.mortgageTerm = mortgageTerm;
    }

 // Getters
    public double getPropertyPrice() {
        return this.propertyPrice;
    }
    public int getMortgageTerm() {
        return this.mortgageTerm;
    }

 // Setters 
    public void setPropertyPrice(double propertyPrice) {
        this.propertyPrice = propertyPrice;
    }
    public void setMortgageTerm(int mortgageTerm) {
        this.mortgageTerm = mortgageTerm;
    }

 // Calculate the deposit percentage
    public double calculateDepositPercentage(double deposit) {
        return (deposit / this.propertyPrice) * 100;
    }
    
 // Calculate the mortgage amount
    public double calculateMortgageAmount(double deposit) {
        return this.propertyPrice - deposit;
    }

 // toString()
    @Override
    public String toString() {
        return "Property Price: £" + propertyPrice
        + ", Mortgage Term: " + mortgageTerm + " years";
    }
}
