
package cinema_app_arrays;


public class MovieTickets implements IMovieTickets {

    public void generateMovieTicketSalesReport() {
        
    String[] movies = {"Napoleon", "Oppenheimer"};
    
    int[][] movieTicketSales = {
                // Jan  ,  Feb   ,  Mar
                {3000, 1500, 1700}, // Napoleon
                {3500, 1200, 1600}  // Oppenheimer   // 2 Rows
       
    };
    
    // 1D Array store the months names
    String[] months = {"JAN", "FEB", "MAR"};
    
    // Outputs the title of the report with a blank line below
    System.out.println("Movie Ticket Sales Report");
    System.out.println();

    // Adds space before the first month
    System.out.print("            ");
    // Loops through each month name and prints it
    for (String month : months) {
    System.out.print(month + "    ");
    }
    System.out.println();

    // Made a new array to hold the total sales per movie.
    // the ( movies.length ) ensures that there is one total for each agent.
    int[] totalTicketSalesPerMovie = new int[movies.length];    
    
    // Nested loop to print the sales per agent

    // Outer loop (i) goes through each agent (row)
    for (int i = 0; i < movies.length; i++) {
         System.out.print(movies[i] + "   ");

        // Inner loop (j) goes through each sale for that agent (column)
        for (int j = 0; j < movieTicketSales[i].length; j++) {
            // propertySales[i][j] accesses a single sale and (long) = neatness
            System.out.print("R " + (long) movieTicketSales[i][j] + "   ");
        }
        // Use the interface method to calculate the total sales for that movies row.
        totalTicketSalesPerMovie[i] = TotalMovieSales(movieTicketSales[i]);   
        System.out.println("R " + String.format("%,d", totalTicketSalesPerMovie[i]));
        
    }

    System.out.println("----------------------------------------------------");
    
    // Display top performing movie
        String topMovie = TopMovie(movies, totalTicketSalesPerMovie);
        System.out.println("Top Performing Movie: " + topMovie);
        System.out.println();
}
    
// Accepts an array of totals (one per movie) and returns index of highest total
@Override
public int TotalMovieSales(int[] movieTicketSales) {
    if (movieTicketSales == null) {
            return 0;
    }
    int total = 0;
    for (int sale : movieTicketSales) {
        total += sale;
    }
    return total;
}
    

@Override
public String TopMovie(String[] movies, int[] totalSales) {
    if (totalSales == null || totalSales.length == 0) {
        return "No data available";    
    }
    int maxIndex = 0;
    for (int i = 1; i < totalSales.length; i++) {
        if (totalSales[i] > totalSales[maxIndex]) {
            maxIndex = i; 
        }
        
    }
     return movies[maxIndex] + " (R " + String.format("%,d", totalSales[maxIndex]) + ")";
    }
}


    
    

