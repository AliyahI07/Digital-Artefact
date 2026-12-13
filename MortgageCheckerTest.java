public class MortgageCheckerTest {

    static int passed = 0;
    static int failed = 0;
    
    public static void check(String description, boolean condition) {
        if(condition) {
            passed++;
            System.out.println("PASS: " + description);
        } else {
            failed++;
            System.out.println("FAIL: " + description);
        }
    }

    // First test to calculate borroiwng capacity
    public static void testCalculateBorrowingCapacity() {

        // Create Applicant object with test data
        Applicant applicant = new Applicant("Test", 25000, 0, 0);
        double actual = applicant.calculateBorrowingCapacity();

        // Check answer is £112.5k
        check ("Borrowing capacity is £112500", actual == 112500);
    }

    // Main Method
    public static void main(String[] args) {

        testCalculateBorrowingCapacity();
        testCalculateDepositPercentage();
        testCheckEligibility();

        System.out.println(passed + " passed, " + failed + " failed");

    }

    // Second test to calculate deposit percentage
    public static void testCalculateDepositPercentage() {

        // Create Mortgage object with test data
        Mortgage mortgage = new Mortgage(50000, 25);

        // Call actual DepositPercentage method
        double actual = mortgage.calculateDepositPercentage(2500);

        check ("Deposit percentage is 5%", actual == 5);
    }

    // Third test to check mortgage eligibility
    public static void testCheckEligibility() {

        // Put in success test data
        MortgageChecker.salary = 25000;
        MortgageChecker.propertyPrice = 50000;
        MortgageChecker.deposit = 5000;
        MortgageChecker.monthlyDebts = 750;
        MortgageChecker.mortgageTerm = 30;

        double maximumDebts = (MortgageChecker.salary / 12) * 0.40;

        // Create Applicant object using the test data
        Applicant applicant = new Applicant("Test",
            MortgageChecker.salary,
            MortgageChecker.deposit,
            MortgageChecker.monthlyDebts);
            
        double borrowingCapacity = applicant.calculateBorrowingCapacity();
    
        // Create Mortgage object using the test data
        Mortgage mortgage = new Mortgage(MortgageChecker.propertyPrice, MortgageChecker.mortgageTerm);
        double mortgageAmount = mortgage.calculateMortgageAmount(MortgageChecker.deposit);

        // Check each eligibility condition
        check("Deposit PASSED",
            MortgageChecker.deposit >= MortgageChecker.propertyPrice * 0.05);
        
        check("Monthly debts PASSED",
            MortgageChecker.monthlyDebts <= maximumDebts);

        check("Borrowing capacity PASSED",
            borrowingCapacity >= mortgageAmount);

    }

}
