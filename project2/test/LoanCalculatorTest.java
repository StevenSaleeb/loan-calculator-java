import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

import java.util.*;

/**
 * Program to test LoanCalculator methods
 * @author Suzanne Balik
 * @author Steven Saleeb
 */
public class LoanCalculatorTest {
      
    // Javadoc all methods to pass checkstyle tool. Reminder that magic numbers are allowed
    // in test program
    
    /** A variable for 0.01 */
     
    public static final double DELTA = 0.01;

    /**
     * Checks that the method calculatePayment gives the right monthly payment for a $1000 loan 
     * and 5% interest rate in 12 months
     */

    @Test
    public void testCalculatePayment1000Interest5Months12() {

        assertEquals(85.61, LoanCalculator.calculatePayment(1000, 5, 12), DELTA, 
                     "LoanCalculator.calculatePayment(1000,5,12)");
    }

    /**
     * Checks that the method calculatePayment gives the right monthly payment for a $1450 loan
     * and 8% interest rate in 2 months
     */

    @Test
    public void testCalculatePayment1450Interest8Months2() {

        assertEquals(732.26, LoanCalculator.calculatePayment(1450, 8, 2), DELTA, 
                     "LoanCalculator.calculatePayment(1450,8,2)");

    }   


    /**
     * Checks that the method calculatePayment gives the right monthly payment for a $23400 loan
     * and 10% interest rate in 10 months
     */

    @Test
    public void testCalculatePayment23400Interest10Months10() {

        assertEquals(2448.58, LoanCalculator.calculatePayment(23400, 10, 10), DELTA, 
                     "LoanCalculator.calculatePayment(23400,10,10)");

    }   

    /**
     * checks that the method calculatePayment accepts valid boundary values and 
     * gives the right monthly payment for 1000000 loan and 10% interest rate in 360 months
     */
    
    @Test
    public void testCalculatePayment1000000Interest10Months360() {

        assertEquals(8775.72, LoanCalculator.calculatePayment(1000000, 10, 360), DELTA, 
                     "LoanCalculator.calculatePayment(1000000,10,360)");

    }   



    /**
     * checks that the getTable method gives the right rows $1000, 5% interest and 12 months
     */
    
    @Test
    public void testGetTable1000Interest5Months12() {

        double[][] expected =  {{4.17, 81.44, 918.56},
                                {3.83, 81.78, 836.78},
                                {3.49, 82.12, 754.66},
                                {3.14, 82.46, 672.20},
                                {2.80, 82.81, 589.39},
                                {2.46, 83.15, 506.24},
                                {2.11, 83.50, 422.74},
                                {1.76, 83.85, 338.89},
                                {1.41, 84.20, 254.70},
                                {1.06, 84.55, 170.15},
                                {0.71, 84.90,  85.25},
                                {0.36, 85.25,   0.00}};
        double[][] actual = LoanCalculator.getTable(1000, 5, 12);
        assertEquals(expected.length, actual.length, "Correct length for first dimension");
        testTwoDArrays(expected, actual);
    }
    
    /**
     * checks that the getTable method gives the right rows $1450, 8% interest and 2 months
     */

    @Test
    public void testGetTable1450Interest8Months2() {
        double[][] expected = {{9.67, 722.59, 727.41},
                               {4.85, 727.41,   0.00}};
        double[][] actual = LoanCalculator.getTable(1450, 8, 2);
        assertEquals(expected.length, actual.length, "Correct length for first dimension");
        testTwoDArrays(expected, actual);
    }
    

    /** 
     * checks that the getTable method gives the right rows $2300, 
     * 10% interest and 5 months 
     */

    @Test
    public void testGetTable2300Interest10Months5() {
        double[][] expected = {{19.17, 452.40, 1847.60},
                               {15.40, 456.17, 1391.44},
                               {11.60, 459.97, 931.47},
                               {7.76, 463.80, 467.67},
                               {3.90, 467.67, 0.00}};

        double[][] actual = LoanCalculator.getTable(2300, 10, 5);
        assertEquals(expected.length, actual.length, "Correct length for first dimension");
        testTwoDArrays(expected, actual);
    }
    
    /** 
     * checks that the getTable method gives the right rows $1000, 
     * 4% interest and 5 months 
     */

    @Test
    public void testGetTable1000Interest4Months5() {
        double[][] expected = {{3.33, 198.67, 801.33},
                               {2.67, 199.33, 602.00},
                               {2.01, 200.00, 402.00},
                               {1.34, 200.66, 201.33},
                               {0.67, 201.33, 0.00}};

        double[][] actual = LoanCalculator.getTable(1000, 4, 5);
        assertEquals(expected.length, actual.length, "Correct length for first dimension");
        testTwoDArrays(expected, actual);
    }

    /**
     * checks that the toString method prints the table neatly for the $1450 loan, 
     * 8% interest, and 2 months.
     */
    @Test
    public void testToString1450Interest8Months2() {
        String expected = "   1     732.26      9.67   722.59    727.41\n" + 
                          "   2     732.26      4.85   727.41      0.00\n";
        double[][] table = {{9.666666666666668, 722.5913621262495, 727.4086378737505},
                            {4.8493909191583375, 727.4086378737578, -7.275957614183426E-12}};
        double payment = 732.2580287929161;
                            
        String actual = LoanCalculator.toString(payment, table);
        assertEquals(expected, actual, "LoanCalculator.toString(payment, table)");
        
        double[][] copy = {{9.666666666666668, 722.5913621262495, 727.4086378737505},
                           {4.8493909191583375, 727.4086378737578, -7.275957614183426E-12}};
        testTwoDArrays(copy, table);
    }
    
    /**
     * Tests that expected and actual are considered equal based on DELTA
     * 
     * @param expected expected array
     * @param actual array to compare to expected
     */
    public void testTwoDArrays(double[][] expected, double[][] actual) {
        for(int i = 0; i < expected.length; i++){
            assertArrayEquals(expected[i], actual[i], DELTA, "Correct values for row " + i);
        } 
    }
    
    /**
     * Test the LoanCalculator methods with invalid values
     */
    @Test
    public void testInvalidMethods() {

        // Invalid test cases are provided for you below - You do NOT
        // need to add additional invalid tests. Just make sure these
        // pass!

        Exception exception = assertThrows(IllegalArgumentException.class,
            () -> LoanCalculator.calculatePayment(0,-1,-2), 
                  "LoanCalculator.calculatePayment(0,-1,-2)");
        assertEquals("Invalid amount", exception.getMessage(),
                     "Testing LoanCalculator.calculatePayment(0,-1,-2) - exception message");
        
        exception = assertThrows(IllegalArgumentException.class,
            () -> LoanCalculator.calculatePayment(100,-1,-2), 
                  "LoanCalculator.calculatePayment(100,-1,-2)");
        assertEquals("Invalid rate", exception.getMessage(),
                     "Testing LoanCalculator.calculatePayment(100,-1,-2) - exception message");
                     
        exception = assertThrows(IllegalArgumentException.class,
            () -> LoanCalculator.calculatePayment(100,1,-2), 
                  "LoanCalculator.calculatePayment(100,1,-2)");
        assertEquals("Invalid months", exception.getMessage(),
                     "Testing LoanCalculator.calculatePayment(100,1,-2) - exception message");
                     
        exception = assertThrows(IllegalArgumentException.class,
            () -> LoanCalculator.getTable(0,-1,-2), 
                  "LoanCalculator.getTable(0,-1,-2)");
        assertEquals("Invalid amount", exception.getMessage(),
                     "Testing LoanCalculator.getTable(0,-1,-2) - exception message");
        
        exception = assertThrows(IllegalArgumentException.class,
            () -> LoanCalculator.getTable(100,-1,-2), 
                  "LoanCalculator.getTable(100,-1,-2)");
        assertEquals("Invalid rate", exception.getMessage(),
                     "Testing LoanCalculator.getTable(100,-1,-2) - exception message");
                     
        exception = assertThrows(IllegalArgumentException.class,
            () -> LoanCalculator.getTable(100,1,-2), 
                  "LoanCalculator.getTable(100,1,-2)");
        assertEquals("Invalid months", exception.getMessage(),
                     "Testing LoanCalculator.getTable(100,1,-2) - exception message");
                     
        exception = assertThrows(IllegalArgumentException.class,
            () -> LoanCalculator.toString(100,null), "LoanCalculator.toString(100,null)");
        assertEquals("Null table", exception.getMessage(),
                     "Testing LoanCalculator.toString(100,null) - exception message");
                     
        double[][] empty = new double[0][0];
        exception = assertThrows(IllegalArgumentException.class,
            () -> LoanCalculator.toString(100,empty), "LoanCalculator.toString(100,empty)");
        assertEquals("Empty table", exception.getMessage(),
                     "Testing LoanCalculator.toString(100,empty) - exception message");
                     
        double[][] invalidRows = {{1, 2, 3},
                                  {4, 5},
                                  {6, 7, 8},
                                  {9, 10, 11, 12}};
        exception = assertThrows(IllegalArgumentException.class,
            () -> LoanCalculator.toString(100,invalidRows), 
                                          "LoanCalculator.toString(100,invalidRows)");
        assertEquals("Invalid rows", exception.getMessage(),
                     "Testing LoanCalculator.toString(100,invalidRows) - exception message");
    }
}