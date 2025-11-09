
package cinema_app_arrays;


public class Cinema_App_Arrays {

    /*
    The main class is kept clean for encapsulation it simply just calls the class
    that is running the main functionality of the app 
    */
    
    public static void main(String[] args) {
        // Created an object for MovieTickets class allows you to use methods from that class
        MovieTickets report = new MovieTickets();
        
        // Calls the method from MovieTickets class to perfrom all calculations and printing 
        report.generateMovieTicketSalesReport();
    }
    
}
