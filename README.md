This programme is an application that allows users to enter their financial information and recieve an estimated assessment of their mortgage affordability, 
based on their details.
It first collects the user's financial details and then uses this information to calculate their deposit percentage of the property price, estimates how 
much they can actually borrow, calculate the mortgage amount required, and assess whether they meet the three eligibility criteria.
The user's results are then displayed individually, showing whether they have passed or failed each eligibility check. User's can also choose whether they want
to complete another assessment.
The purpose of this application is to provide users with a simple and accessible way to estimate their mortgage affordability based on a set of predefined rules.

Project Structure
This project consists of four java files:
- MortgageChecker.java = Main programme. Handles user input, input validation, mortgage eligibility checks and display results.
- Applicant.java = OOP class that stores applicant details and calculates borrowing capacity.
- Mortgage.java = OOP class that stores mortgage details and calculates deposit percentage.
- MortgageCheckerTest.java = Automated testing class containing tests for borrowing capacity, deposit percentage, and eligibility.

How to Use the Main Programme
1. Run the MortgageChecker.java file
2. Enter your first name when prompted
3. Enter your annual salary
4. Enter the property price
5. Enter your deposit amount
6. Enter your total monthly debts
7. Enter your preferred mortgage term in years
8. The programme will calculate your mortgage affordability and display results of all three checks
9. Choose Yes to complete another assesment and No to exit the programme

The programme will validate numerical inputs and ask user to re enter values that do not meet the input requirements.

How to Run Automated Tests
1. Open MortgageCheckerTest.java file
2. Run the file using the Java Run option
3. The automated tests will run and display whether each passed or failed
4. The final counter will display total of passed and failed checks.
