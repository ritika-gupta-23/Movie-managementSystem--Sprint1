# Movie-managementSystem--Sprint1

/*Create a Movie class with the following attributes:
Movie ID
Movie Name
Director Name
Genre
Ticket Price
Requirements
Add a new movie.
Display all movies.
Search movie by Movie ID.
Update movie details.
Delete a movie.
Search movies by genre.
Handle invalid movie ID using custom exception.
Handle duplicate movie ID.
Handle invalid ticket price.
Use a menu-driven application with Scanner*/


import java.util.HashMap;
import java.util.InputMismatchException;
import java.util.Map;
import java.util.Scanner;

class MovieNotFoundException extends Exception {
    public MovieNotFoundException(String message) {
        super(message);
    }
}

class DuplicateMovieException extends Exception {
    public DuplicateMovieException(String message) {
        super(message);
    }
}

class InvalidPriceException extends Exception {
    public InvalidPriceException(String message) {
        super(message);
    }
}

class Movie {
    int movieId;
    String movieName;
    String director;
    String genre;
    double ticketPrice;

    Movie(int movieId, String movieName,
          String director, String genre,
          double ticketPrice) {

        this.movieId = movieId;
        this.movieName = movieName;
        this.director = director;
        this.genre = genre;
        this.ticketPrice = ticketPrice;
    }

    void display() {
        System.out.println("Movie ID: " + movieId);
        System.out.println("Movie Name: " + movieName);
        System.out.println("Director: " + director);
        System.out.println("Genre: " + genre);
        System.out.println("Ticket Price: " + ticketPrice);
        System.out.println("------------------------");
    }
}

public class MovieManagementSystem {
//Map<K,V> k-key ,v-value
    static HashMap<Integer, Movie> movies =
            new HashMap<>();

    static Scanner sc = new Scanner(System.in);

    // Add Movie
    static void addMovie() throws DuplicateMovieException, InvalidPriceException  {

        System.out.print("Enter Movie ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        if (movies.containsKey(id)) {
            throw new DuplicateMovieException(
                    "Movie ID already exists!");
        }

        System.out.print("Enter Movie Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Director Name: ");
        String director = sc.nextLine();

        System.out.print("Enter Genre: ");
        String genre = sc.nextLine();

        System.out.print("Enter Ticket Price: ");
        double price = sc.nextDouble();

        if (price <= 0) {
            throw new InvalidPriceException(
                    "Ticket price must be greater than zero!");
        }

        Movie m = new Movie(id, name, director,
                            genre, price);

        movies.put(id, m);

        System.out.println("Movie added successfully!");
    }

    // Display All Movies
    static void displayMovies() {

        if (movies.isEmpty()) {
            System.out.println("No movies available!");
            return;
        }

        for (Map.Entry<Integer, Movie> entry :
                movies.entrySet()) {

            entry.getValue().display();
        }
    }

    // Search Movie
    static void searchMovie() throws MovieNotFoundException {

        System.out.print("Enter Movie ID: ");
        int id = sc.nextInt();

        if (!movies.containsKey(id)) {
            throw new MovieNotFoundException(
                    "Movie not found!");
        }

        movies.get(id).display();
    }

    // Update Movie
    static void updateMovie() throws MovieNotFoundException, InvalidPriceException {

        System.out.print("Enter Movie ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        if (!movies.containsKey(id)) {
            throw new MovieNotFoundException(
                    "Movie not found!");
        }

        Movie m = movies.get(id);

        System.out.print("Enter New Movie Name: ");
        m.movieName = sc.nextLine();

        System.out.print("Enter New Director: ");
        m.director = sc.nextLine();

        System.out.print("Enter New Genre: ");
        m.genre = sc.nextLine();

        System.out.print("Enter New Ticket Price: ");
        double price = sc.nextDouble();

        if (price <= 0) {
            throw new InvalidPriceException(
                    "Invalid ticket price!");
        }

        m.ticketPrice = price;

        System.out.println("Movie updated successfully!");
    }

    // Delete Movie
    static void deleteMovie() throws MovieNotFoundException {

        System.out.print("Enter Movie ID: ");
        int id = sc.nextInt();

        if (!movies.containsKey(id)) {
            throw new MovieNotFoundException(
                    "Movie not found!");
        }

        movies.remove(id);

        System.out.println("Movie deleted successfully!");
    }

    // Search by Genre
    static void searchByGenre() {

        sc.nextLine();

        System.out.print("Enter Genre: ");
        String genre = sc.nextLine();

        boolean found = false;

        for (Movie m : movies.values()) {

            if (m.genre.equalsIgnoreCase(genre)) {
                m.display();
                found = true;
            }
        }

        if (!found) {
            System.out.println("No movies found in this genre!");
        }
    }

    public static void main(String[] args) {

        int choice = 0;

        do {
            try {
                System.out.println("\n===== MOVIE MANAGEMENT SYSTEM =====");
                System.out.println("1. Add Movie");
                System.out.println("2. Display All Movies");
                System.out.println("3. Search Movie");
                System.out.println("4. Update Movie");
                System.out.println("5. Delete Movie");
                System.out.println("6. Search By Genre");
                System.out.println("7. Exit");

                System.out.print("Enter Choice: ");
                choice = sc.nextInt();

                switch (choice) {

                    case 1:
                        addMovie();
                        break;

                    case 2:
                        displayMovies();
                        break;

                    case 3:
                        searchMovie();
                        break;

                    case 4:
                        updateMovie();
                        break;

                    case 5:
                        deleteMovie();
                        break;

                    case 6:
                        searchByGenre();
                        break;

                    case 7:
                        System.out.println("Thank you!");
                        break;

                    default:
                        System.out.println("Invalid choice!");
                }

            } catch (MovieNotFoundException |
                     DuplicateMovieException |
                     InvalidPriceException e) {

                System.out.println("Error: " + e.getMessage());

            } catch (InputMismatchException e) {

                System.out.println("Please enter valid input!");
                sc.nextLine();

            } catch (Exception e) {

                System.out.println("Error: " + e.getMessage());
                sc.nextLine();
            }

        } while (choice != 7);

        sc.close();
    }
}

