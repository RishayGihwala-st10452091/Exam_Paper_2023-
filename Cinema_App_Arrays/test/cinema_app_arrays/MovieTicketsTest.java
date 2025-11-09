
package cinema_app_arrays;

import org.junit.Test;
import static org.junit.Assert.*;


public class MovieTicketsTest {
    
    /**
    * Test of TotalMovieSales method, of class MovieTickets.
    * This test supplies movie ticket sales to the TotalMovieSales method 
    * and determines that the correct total sales value is returned.
    */
    @Test
    public void CalculateTotalSales_ReturnsExpectedTotalSales() {
        System.out.println("CalculateTotalSales_ReturnsExpectedTotalSales");
        
        // Create test data - monthly sales for one movie
        int[] movieTicketSales = {3000, 1500, 1700};
        MovieTickets instance = new MovieTickets();
        
        // Expected result: add ticket sales = TOTAL
        int expResult = 6200;
        
        // Call the method being tested
        int result = instance.TotalMovieSales(movieTicketSales);
        
        // Verify the correct total is returned
        assertEquals(expResult, result);
    }

    /**
     * Test of TopMovie method, of class MovieTickets.
     * This test determines the top performing movie and tests that it works correctly.
     */
    @Test
    public void TopMovieSales_ReturnTopMovie() {
        System.out.println("TopMovieSales_ReturnTopMovie");
        
        // Create test data
        String[] movies = {"Napoleon", "Oppenheimer"};
        int[] totalSales = {6200, 6300}; // Napoleon has higher sales
        
        MovieTickets instance = new MovieTickets();
        
        // Expected result: Oppenheimer should be returned as top movie
        String expResult = "Oppenheimer";
        
        // Call the method being tested
        String result = instance.TopMovie(movies, totalSales);
        
        // Verify the correct top movie is returned
        assertEquals(expResult, result);
    }
}