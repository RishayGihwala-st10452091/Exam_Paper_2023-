
package cinema_app_arrays;

// Includes all the method names that the MovieTickets class must include 

public interface IMovieTickets {
    
    // method will be applied in Movietickets class returns the total movie sales
    int TotalMovieSales(int[] movieTicketSales);
    
    // method will be applied in MovieTickets class returns the Topmovie 
    String TopMovie(String[]movies,int[]totalSales);
}
