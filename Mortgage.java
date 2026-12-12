public class Mortgage {

 // Attributes
    private double propertyPrice;
    private int mortgageTerm;

 //  Constructor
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


 // toString()
    public String toString() {
        return "Property Price: £" + propertyPrice
        + ", Mortgage Term: " + mortgageTerm + " years";
    }


}
