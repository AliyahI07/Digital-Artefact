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

        // Create Applicant and Mortgage objects using users details
        getUserDetails(scanner);
        Applicant applicant = new Applicant(first, salary, deposit, monthlyDebts);
        Mortgage mortgage = new Mortgage(propertyPrice, mortgageTerm);

        // Calculate mortgage affordability figures:
        // Call Method 2
       double depositPercentage = calculateDepositPercentage();

        // Calculate monthly salary and max monthly debts
        double monthlySalary = salary / 12;
        double maximumDebts = monthlySalary * 0.40;
        
        // Use Applicant object to calculate borrowing capacity
        double borrowingCapacity = applicant.calculateBorrowingCapacity();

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
        while (mortgageTerm <= 10) {
            System.out.println("Invalid, your mortgage term must be more than 10 years.");
            System.out.println("Please enter your mortage term in years again.");
            mortgageTerm = scanner.nextInt();
        }
           System.out.println("Thank you for providing your details, " + first + " So your salary is £" + salary + ", your deposit is £" + deposit + ", the property price is £ " + propertyPrice + ", your monthly debts are £" + monthlyDebts + ", and you want a mortgage term of " + mortgageTerm + " years.");

    } // Closes getUserDetails Method


    // METHOD 2 - calculates deposit percentage
    public static double calculateDepositPercentage() {
        return (deposit / propertyPrice) * 100;

    } // Closes calculateDepositPercentage Method


    // METHOD 4 - checks overall mortgage elibility
    public static void checkEligibility(double maximumDebts, double borrowingCapacity, double mortgageAmount) {
     
        // Added Arrays to store eligibility criteria and results,
        // allowing the programme to check and display all three outcomes.
        String[] eligibilityCriteria = {
            "Deposit is at least 5%",
            "Monthly debts are within the limit",
            "Borrowing capacity is sufficient"
        };

        boolean[] eligibilityResults = new boolean[3];

        eligibilityResults[0] = deposit >= propertyPrice * 0.05;
        eligibilityResults[1] = monthlyDebts <= maximumDebts;
        eligibilityResults[2] = borrowingCapacity >= mortgageAmount;

        for (int i = 0; i < eligibilityCriteria.length; i++) {
            if (eligibilityResults[i]) {
                System.out.println(eligibilityCriteria[i] + ": PASSED");
            } else {
                System.out.println(eligibilityCriteria[i] + ": FAILED");
            }
        }

        if (eligibilityResults[0] && eligibilityResults[1] && eligibilityResults[2]) {
            System.out.println("Congratulations! You have passed all eligibility checks.");
        } else {
            System.out.println("Sorry, you did not pass all eligibility checks.");
        }

    } // Closes checkEligibility Method


    // METHOD 5 FINAL - displays the user's results
    public static void displayResults(double depositPercentage, double borrowingCapacity, double mortgageAmount) {

        System.out.println("________________________________________");
        System.out.println("Here are your mortgage assesment results");

        System.out.println("Your deposit is " + depositPercentage + "% of the property price.");
        System.out.println("Your estimated borrowing capacity is £" + borrowingCapacity);
        System.out.println("The mortgage amount required is £" + mortgageAmount);

    } // Closes displayResults Method




} // Closes MortgageChecker class