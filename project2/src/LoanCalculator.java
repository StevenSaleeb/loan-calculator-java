import java.util.Scanner;

/**
 * a program that calculates the monthly payment and creates an amortization table for a loan
 * the table will have the monthly payments, interest, loan, and balance
 * 
 * @author Steven Saleeb
 */

public class LoanCalculator {

    /** Max loan amount for the user to enter */
    public static final int LOAN_MAX = 1000000;

    /** Min loan amount for the user to enter */
    public static final int LOAN_MIN = 1000;

    /** Max number of months the user can enter */
    public static final int MONTHS_MAX = 360;

    /** The number of months in a year, used to convert an annual interest rate to a monthl */
    public static final int MONTHS_IN_ONE_YEAR = 12;

        /**
         * using the main method to start the program and test methods 
         * inside the loan calculator system
         * @param args line arguments
         */
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        String option = "";
        
        while (!option.equalsIgnoreCase("Q")) {
            
            displayMenu();
            
            option = in.next().toUpperCase();
            if (!option.equalsIgnoreCase("P") && !option.equals("T") && !option.equals("Q")){
                System.out.println("Invalid option");
                System.out.println(" ");
                continue;
            }
            
            if (option.equalsIgnoreCase("P") || option.equals("T")) {
                System.out.print("Loan amount: ");
                
                if (!in.hasNextInt()){
                    System.out.println("Invalid amount");
                    in.next();
                    System.out.println(" ");
                    
                    continue;
                    
                }
                int loanAmount = in.nextInt();
                
                if ( (loanAmount < LOAN_MIN) || (loanAmount > LOAN_MAX) ){
                    System.out.println("Invalid amount");
                    System.out.println(" ");
                    continue;
                }
                System.out.print("Interest rate: ");
                if ((!in.hasNextInt())) {
                    System.out.print("Invalid rate");
                    in.next();
                    System.out.println(" ");
                    System.out.println(" ");
                    continue;
                }
                int annualInterestRate = in.nextInt();
                if ( ( annualInterestRate < 1) || 
                    ( annualInterestRate > 10)) {
                    System.out.print("Invalid rate");
                    System.out.println(" ");
                    System.out.println(" ");
                    continue;
                }
                System.out.print("Number of months: ");
                if( !in.hasNextInt()){
                    System.out.print("Invalid months");
                    in.next();
                    System.out.println(" ");
                    System.out.println(" ");

                    
                    continue;
                }
                int numberOfMonths = in.nextInt();
                if (( numberOfMonths < 2) || ( numberOfMonths > MONTHS_MAX)){
                    System.out.print("Invalid months");
                    System.out.println(" ");
                    System.out.println(" ");
                    continue;
                }
                if (option.equalsIgnoreCase("P")) {
                    System.out.printf("Monthly payment: " + "$%.2f", calculatePayment(loanAmount, 
                        annualInterestRate,numberOfMonths));
                    System.out.println(" ");
                    System.out.println(" ");
                }
                if (option.equalsIgnoreCase("T")) {
                    System.out.println();
                    System.out.println("Number  Payment  Interest     Loan   Balance");
                    System.out.println("--------------------------------------------");
                    double[][] table = getTable(loanAmount,annualInterestRate,numberOfMonths);
                    double payment = calculatePayment( loanAmount, 
                        annualInterestRate, numberOfMonths);
                    System.out.print(toString(payment, table));
                    System.out.println();
                }
                
            }
        } in.close();
    }

       /**
        * A method to display the menu for the user if he entered an incorrect input
        */
    public static void displayMenu() {

        System.out.println("Loan Calculator - Please choose an option.");
        System.out.println("");
        System.out.println("P - Payment");
        System.out.println("T - Table");
        System.out.println("Q - Quit");
        System.out.println("");
        System.out.print("Option: ");
        
        
        
    

        
        
        
        
    }

/**
 * Calculates and returns monthly payment amount using a formula
 * Throws an IllegalArgumentException with the message, "Invalid amount",
 * if loanAmount less than or equal to 0
 * Throws an IllegalArgumentException with the message, "Invalid rate",
 * if annualInterestRate less than or equal to 0 
 * Throws an IllegalArgumentException with the message, "Invalid months",
 * if numberOfMonths less than or equal to 0 
 * @param loanAmount the total amount of the loan
 * @param annualInterestRate the yearly interest rate
 * @param numberOfMonths how many months to pay the loan
 * @return the monthly payment
 * @throws IllegalArgumentException with the message, "Invalid amount"
 * @throws IllegalArgumentException with the message, "Invalid rate"
 * @throws IllegalArgumentException with the message, "Invalid months"
 * 
 */

    public static double calculatePayment(int loanAmount, 
        int annualInterestRate,int numberOfMonths) { 
        if (loanAmount <= 0) {
            throw new IllegalArgumentException("Invalid amount");
        }
        if (annualInterestRate <= 0) {
            throw new IllegalArgumentException("Invalid rate");
        }
        if (numberOfMonths <= 0){
            throw new IllegalArgumentException("Invalid months");

        }

        double monthlyInterestRate = (annualInterestRate / 100.0) / MONTHS_IN_ONE_YEAR;
        double monthlyPayment = (loanAmount * monthlyInterestRate * 
            Math.pow(1 + monthlyInterestRate, numberOfMonths) /
            (Math.pow(1 + monthlyInterestRate, numberOfMonths) - 1));
            
        return monthlyPayment;
    }
/**
 * Returns a 2D array of doubles with a row for each month and
 * three columns. 
 * Column 0 for a row contains the portion of that row's monthly payment
 * used to pay the monthly interest on the loan balance.
 * Column 1 for a row contains the portion of that row's monthly payment
 * used to decrease the loan balance
 * Column 2 for a row contains the remaining loan balance after the monthly payment
 * Throws an IllegalArgumentException with the message, "Invalid amount",
 * if loanAmount less than or equal to 0
 * Throws an IllegalArgumentException with the message, "Invalid rate",
 * if annualInterestRate less than or equal to 0 
 * Throws an IllegalArgumentException with the message, "Invalid months",
 * if numberOfMonths less than or equal to 0
 * @param loanAmount the total amount of the loan
 * @param annualInterestRate the yearly interest rate
 * @param numberOfMonths how many months to pay the loan
 * @return table for the user to see all the informations
 * @throws IllegalArgumentException with the message, "Invalid amount"
 * @throws IllegalArgumentException with the message, "Invalid rate"
 * @throws IllegalArgumentException with the message, "Invalid months"
 * 
 */

    public static double[][] getTable(int loanAmount, int annualInterestRate,int numberOfMonths ) {
        if (loanAmount <= 0) {
            throw new IllegalArgumentException("Invalid amount");
        }
        if (annualInterestRate <= 0) {
            throw new IllegalArgumentException("Invalid rate");
        }
        if (numberOfMonths <= 0){
            throw new IllegalArgumentException("Invalid months");

        }
        double payment = calculatePayment(loanAmount, annualInterestRate, numberOfMonths);
        double monthlyInterestRate = (annualInterestRate / 100.0) / MONTHS_IN_ONE_YEAR;
        double balance = loanAmount;
        double[][] table = new double[numberOfMonths][3];
        for (int i = 0; i < numberOfMonths; i++) {
            double interest = balance * monthlyInterestRate;
            double loan = payment - interest;
            balance -= loan;
            table[i][0] = interest;
            table[i][1] = loan;
            table[i][2] = balance;


        }
        
        
        return table;
                                  
    }

/**
 * Returns a formatted version of the amortization table for a loan
 * that contains a String for each row followed by a newline character
 * Use the toString() method below to get a formatted String for
 * each row that contains the month number, payment amount, interest
 * portion of the monthly payment, loan portion of the monthly payment, and remaining balance.
 * Throws an IllegalArgumentException with the message, "Null table", if table is null
 * Throws an IllegalArgumentException with the message, "Empty table", 
 * if the number of rows in the table is 0.
 * Throws an IllegalArgumentException with the message, "Invalid rows",
 * if each row does not have exactly 3 elements.
 * @param payment the monthly payment
 * @param table the loan table
 * @return printed table
 * @throws IllegalArgumentException with the message, "Null table"
 * @throws IllegalArgumentException with the message, "Empty table"
 * @throws IllegalArgumentException with the message, "Invalid rows"
 * 
 */


    public static String toString(double payment, double[][] table) {

        if (table == null) {
            throw new IllegalArgumentException("Null table");
        }

        if (table.length == 0){
            throw new IllegalArgumentException("Empty table");
        }
        for(int i = 0; i < table.length; i++){
            if (table[i].length != 3){
                throw new IllegalArgumentException("Invalid rows");
            }
        }
        String printedTable = "";

        for (int i = 0; i < table.length; i++){
            double interest = table[i][0];
            double loan = table[i][1];
            double balance = table[i][2];

            printedTable += toString(i + 1, payment, interest, loan, balance) + "\n";
        }
        return printedTable;

    }


/**
 * Returns a formatted string for a row of the table and uses the absolute value
 * of the balance to handle the case where the final balance may be a very small negative number.
 * @param number the number of the month
 * @param payment the monthly payment
 * @param interest the interest on the payment 
 * @param loan the portion of the payment used to decrease the loan balance 
 * @param balance the remaining loan balance 
 * @return a formatted loan info
 */

    public static String toString(int number, double payment,
        double interest, double loan, double balance) {


        return String.format("%4d %10.2f %9.2f %8.2f %9.2f", number, payment,
                         interest, loan, Math.abs(balance));
    } 

}