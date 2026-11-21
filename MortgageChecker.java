import java.util.Scanner;
public class MortgageChecker {

    public static void main(String[] args) {
        Scanner scanner = new Scanner (System.in);
      
        // Welcome Screen
        System.out.println("============================");
        System.out.println("Mortgage Eligibility Checker");
        System.out.println("============================");
        System.out.println("Welcome!");
        System.out.println("This programme will help you check your morgtage affordability, estimate how much you can borrow, and calculate your monthly mortage repayments.");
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
        int mortgageTerm = scanner.Int(); 

        //Set Example Mortgage Interest Rate 
        double interestRate = 4.5;
















        


    }
}
