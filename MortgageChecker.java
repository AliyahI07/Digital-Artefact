import java.util.Scanner;
public class MortgageChecker {

    public static void main(String[] args) {
        Scanner scanner = new Scanner (System.in);
      
        // Welcome Screen
        System.out.println("============================");
        System.out.println("Mortgage Eligibility Checker");
        System.out.println("============================");
        System.out.println("Welcome!");
        System.out.println("This programme will help you check your morgtage affordability and estimate how much you can borrow,.");
        System.out.println("-----------------------------");
        System.out.println("Let's get started!");


        //Collect User Information
        System.out.println("Let's begin with collecting your details");

        System.out.println("What is your first name?");
        String first = scanner.nextLine();
        System.out.println("Hello " + first);

        System.out.println("What is your annual salary?");
        double salary = scanner.nextDouble();

        System.out.println("What is your deposit?");
        double deposit = scanner.nextDouble();

        System.out.println("What is the propperty price?");
        double propertyPrice = scanner.nextDouble();

        System.out.println("What are your total monthly debts?");
        double monthlyDebts = scanner.nextDouble();

        System.out.println("How many years would you like the mortgage for?");
        int mortgageTerm = scanner.nextInt(); 

        //Set Example Mortgage Interest Rate 
        double interestRate = 4.5;

        System.out.println("Thank you for providing your details, " + first + " So your salary is £" + salary + ", your deposit is £" + deposit + ", the property price is £ " + propertyPrice + ", your monthly debts are £" + monthlyDebts + ", and you want a mortgage term of " + mortgageTerm + " years. The interest rate is " + interestRate + "%");

        // First validation checks (input)
        if (salary <= 0) {
            System.out.println("Invalid, salary must be greater than £0.");
        }

        if (propertyPrice <= 0 ) {
            System.out.println("Invalid, the property price must be greater than £0.");
        }

        if (mortgageTerm <= 0) {
            System.out.println("Invalid, your mortgage term must be greater than 0 years.");
        }

        if (deposit < 0 ) {
            System.out.println("Invalid, deposit must be greater than £0.");
        }

        if (deposit > propertyPrice) {
            System.out.println("Invalid, your deposit must not exceed the price of the property.");
        }

        if (monthlyDebts < 0 ) {
            System.out.println("Invalid, your monthly debts should not be less than £0.");
        }

        // Second mortgage affordabiity and eligibility checks
        //Deposit check
        if (deposit < propertyPrice * 0.05) {
            System.out.println("Inavlid, your deposit must be at least 5% of the property's price.");
        }

        //Monthly debts check
        double monthlySalary = salary/12;
        double maximumDebts = monthlySalary * 0.40;
        if (monthlyDebts > maximumDebts) {
            System.out.println("Your monthly debts  are too high compared to your monthly income.");
        }

        // Borrowing capacity check (own rule 4.5)
        // Mortgage amount = property price - deposit
        double borrowingCapacity = salary * 4.5;
        double mortgageAmount = propertyPrice - deposit;
        if (borrowingCapacity < mortgageAmount) {
            System.out.println("Sorry, you cannot afford this mortgage due to insufficient borrowing capacity.");
        }

        // Overall eligibility assesment
        if (salary <= 0 || deposit < 0 || propertyPrice <= 0 || mortgageTerm <= 0 || deposit > propertyPrice || monthlyDebts < 0 ) {
            System.out.println("Your information is invalid. Please check your answers.");
        } else if (deposit < propertyPrice * 0.05 || monthlyDebts > maximumDebts || borrowingCapacity < mortgageAmount) {
            System.out.println("Unfortunately, you do not meet our mortgage eligibility criteria.");
        } else {
            System.out.println("Congratulations, you meet our mortgage eligibility criteria.");
            System.out.println("Your estimated borrowing capacity is £ " + borrowingCapacity);
        }



    }
}
    