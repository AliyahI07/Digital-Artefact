import java.util.Scanner;
public class MortgageChecker {
    
    // Global variables 
    static String first;
    static double salary;
    static double propertyPrice;
    static double deposit;
    static double monthlyDebts;
    static int mortgageTerm;

    public static void main(String[] args) {
        Scanner scanner = new Scanner (System.in);
        String choice;
        do {
      
        // Welcome Screen
        System.out.println("============================");
        System.out.println("Mortgage Eligibility Checker");
        System.out.println("============================");
        System.out.println("Welcome!");
        System.out.println("This programme will help you check your morgtage affordability and estimate how much you can borrow.");
        System.out.println("-----------------------------");
        System.out.println("Let's get started!");

        // Call Method 1
        getUserDetails(scanner);

        
        // Calculate mortgage affordability figures:

        // Call Method 2
       double depositPercentage = calculateDepositPercentage();

        // Calculate monthly salary and max monthly debts
        double monthlySalary = salary / 12;
        double maximumDebts = monthlySalary * 0.40;
        
        // Call Method 3
        double borrowingCapacity = calculateBorrowingCapacity();


        // Calculate mortgage amount = property price - deposit
        double mortgageAmount = propertyPrice - deposit;


        // Call Method 4
        checkEligibility(maximumDebts, borrowingCapacity, mortgageAmount);

        // Call Method 5
        displayResults(depositPercentage, borrowingCapacity, mortgageAmount);


      
        // Ask the user if they want another assesment
        scanner.nextLine();
        System.out.println("Do you want to complete another mortgage assesment? (yes/no)");
        choice = scanner.nextLine();

        // Check the users answer
        while (!choice.equalsIgnoreCase("yes") && !choice.equalsIgnoreCase("no")) {
            System.out.println("Invalid choice, please enter yes or no.");
            choice = scanner.nextLine();
        }

        // End of the do while
    } while (choice.equalsIgnoreCase("yes"));

    } // Closes main method


    // METHOD 1 NEW - collects and validates user details
    public static void getUserDetails(Scanner scanner) {
    
        // Collect user information
        System.out.println("Let's begin with collecting your details");

        System.out.println("What is your first name?");
        first = scanner.nextLine();
        System.out.println("Hello " + first);

        // Loops to validate
        System.out.println("What is your annual salary?");
        salary = scanner.nextDouble();
        while (salary <= 0) {
            System.out.println("Invalid, salary must be greater than £0.");
            System.out.println("Please enter your salary again.");
            salary = scanner.nextDouble();
        }

        System.out.println("What is the property price?");
        propertyPrice = scanner.nextDouble();
        while (propertyPrice <= 0) {
            System.out.println("Invalid, property price must be greater than £0.");
            System.out.println("Please enter your property price again.");
            propertyPrice = scanner.nextDouble();
        }

        System.out.println("How much is your deposit?");
        deposit = scanner.nextDouble();
        while (deposit < 0 || deposit > propertyPrice) {
            System.out.println("Inavlid, deposit cannot be less than £0, or greater than the property price.");
            System.out.println("Please enter your deposit again.");
            deposit = scanner.nextDouble();
        }

        System.out.println("What are your total monthly debts?");
        monthlyDebts = scanner.nextDouble();
        while (monthlyDebts < 0) {
            System.out.println("Invalid, youur monthly debts must not be less than £0.");
            System.out.println("Please enter your total monthly debts again.");
            monthlyDebts = scanner.nextDouble();
        }

        System.out.println("How many years would you like the mortgage for?");
        mortgageTerm = scanner.nextInt();
        while (mortgageTerm <= 0) {
            System.out.println("Invalid, your mortgage term must be more than 0 years.");
            System.out.println("Please enter your mortage term in years again.");
            mortgageTerm = scanner.nextInt();
        }
           System.out.println("Thank you for providing your details, " + first + " So your salary is £" + salary + ", your deposit is £" + deposit + ", the property price is £ " + propertyPrice + ", your monthly debts are £" + monthlyDebts + ", and you want a mortgage term of " + mortgageTerm + " years.");

    } // Closes getUserDetails Method


    // METHOD 2 - calculates deposit percentage
    public static double calculateDepositPercentage() {
        return (deposit / propertyPrice) * 100;

    } // Closes calculateDepositPercentage Method


    // METHOD 3 - calculates borrowing capacity
    public static double calculateBorrowingCapacity() {
        return salary * 4.5;

    } // Closes calculateBorrowwingCapacity Method


    // METHOD 4 - checks overall mortgage elibility
    public static void checkEligibility(double maximumDebts, double borrowingCapacity, double mortgageAmount) {
         if (deposit < propertyPrice * 0.05) {
            System.out.println("Sorry, your deposit is below the required 5%.");

        } else if (monthlyDebts > maximumDebts) {
            System.out.println("Sorry, your monthly debts are too high compared to your salary.");

        } else if (borrowingCapacity < mortgageAmount) {
            System.out.println("Sorry, your borriwng capacity is insufficient.");

        } else {
            System.out.println("Congratulations, you meet out mortgage eligibility criteria.");
            System.out.println("Your estimated borrowing capacity is £ " + borrowingCapacity);
        }

    } // Closes checkEligibility Method

    // METHOD 5 FINAL - displays the user's results
    public static void displayResults(double depositPercentage, double borrowingCapacity, double mortgageAmount) {

        System.out.println("Here are your mortgage assesment results");

        System.out.println("Your deposit is " + depositPercentage + "% of the property price.");
        System.out.println("Your estimated borrowing capacity is £" + borrowingCapacity);
        System.out.println("The mortgage amount required is £" + mortgageAmount);

    } // Closes displayResults Method




} // Closes MortgageChecker class