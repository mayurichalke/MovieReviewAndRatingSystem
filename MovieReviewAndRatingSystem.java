package com.dec1;

import java.util.HashMap;
import java.util.InputMismatchException;
import java.util.Map;
import java.util.Scanner;

// Custom Exception 1
class MovieNotFoundException extends Exception {
    public MovieNotFoundException(String message) {
        super(message);
    }
}

// Custom Exception 2
class DuplicateMovieException extends Exception {
    public DuplicateMovieException(String message) {
        super(message);
    }
}

// Custom Exception 3
class InvalidRatingException extends Exception {
    public InvalidRatingException(String message) {
        super(message);
    }
}

// Movie Review Class
class MovieReview {
    int movieId;
    String movieName;
    String reviewerName;
    String genre;
    double rating;
    String review;

    MovieReview(int movieId, String movieName,
                String reviewerName, String genre,
                double rating, String review) {

        this.movieId = movieId;
        this.movieName = movieName;
        this.reviewerName = reviewerName;
        this.genre = genre;
        this.rating = rating;
        this.review = review;
    }

    void display() {
        System.out.println("Movie ID: " + movieId);
        System.out.println("Movie Name: " + movieName);
        System.out.println("Reviewer Name: " + reviewerName);
        System.out.println("Genre: " + genre);
        System.out.println("Rating: " + rating + "/5");
        System.out.println("Review: " + review);
        System.out.println("----------------------------");
    }
}

// Main Class
public class MovieReviewAndRatingSystem {

    static HashMap<Integer, MovieReview> movies =
            new HashMap<>();

    static Scanner sc = new Scanner(System.in);

    // 1. Add Movie Review
    static void addReview()
            throws DuplicateMovieException,
                   InvalidRatingException {

        System.out.print("Enter Movie ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        if (movies.containsKey(id)) {
            throw new DuplicateMovieException(
                    "Movie ID already exists!");
        }

        System.out.print("Enter Movie Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Reviewer Name: ");
        String reviewer = sc.nextLine();

        System.out.print("Enter Genre: ");
        String genre = sc.nextLine();

        System.out.print("Enter Rating (1-5): ");
        double rating = sc.nextDouble();
        sc.nextLine();

        if (rating < 1 || rating > 5) {
            throw new InvalidRatingException(
                    "Rating must be between 1 and 5!");
        }

        System.out.print("Enter Your Review: ");
        String review = sc.nextLine();

        MovieReview m = new MovieReview(
                id, name, reviewer, genre, rating, review);

        movies.put(id, m);

        System.out.println("Movie review added successfully!");
    }

    // 2. Display All Reviews
    static void displayReviews() {

        if (movies.isEmpty()) {
            System.out.println("No movie reviews available!");
            return;
        }

        for (Map.Entry<Integer, MovieReview> entry :
                movies.entrySet()) {

            entry.getValue().display();
        }
    }

    // 3. Search Movie Review
    static void searchReview()
            throws MovieNotFoundException {

        System.out.print("Enter Movie ID: ");
        int id = sc.nextInt();

        if (!movies.containsKey(id)) {
            throw new MovieNotFoundException(
                    "Movie review not found!");
        }

        movies.get(id).display();
    }

    // 4. Update Movie Review
    static void updateReview()
            throws MovieNotFoundException,
                   InvalidRatingException {

        System.out.print("Enter Movie ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        if (!movies.containsKey(id)) {
            throw new MovieNotFoundException(
                    "Movie review not found!");
        }

        MovieReview m = movies.get(id);

        System.out.print("Enter New Movie Name: ");
        String name = sc.nextLine();

        System.out.print("Enter New Reviewer Name: ");
        String reviewer = sc.nextLine();

        System.out.print("Enter New Genre: ");
        String genre = sc.nextLine();

        System.out.print("Enter New Rating (1-5): ");
        double rating = sc.nextDouble();
        sc.nextLine();

        if (rating < 1 || rating > 5) {
            throw new InvalidRatingException(
                    "Rating must be between 1 and 5!");
        }

        System.out.print("Enter New Review: ");
        String review = sc.nextLine();

        m.movieName = name;
        m.reviewerName = reviewer;
        m.genre = genre;
        m.rating = rating;
        m.review = review;

        System.out.println("Movie review updated successfully!");
    }

    // 5. Delete Movie Review
    static void deleteReview()
            throws MovieNotFoundException {

        System.out.print("Enter Movie ID: ");
        int id = sc.nextInt();

        if (!movies.containsKey(id)) {
            throw new MovieNotFoundException(
                    "Movie review not found!");
        }

        movies.remove(id);

        System.out.println("Movie review deleted successfully!");
    }

    // 6. Search Reviews By Genre
    static void searchByGenre() {

        sc.nextLine();

        System.out.print("Enter Genre: ");
        String genre = sc.nextLine();

        boolean found = false;

        for (MovieReview m : movies.values()) {

            if (m.genre.equalsIgnoreCase(genre)) {
                m.display();
                found = true;
            }
        }

        if (!found) {
            System.out.println(
                    "No movie reviews found in this genre!");
        }
    }

    // 7. Calculate Average Rating
    static void averageRating() {

        if (movies.isEmpty()) {
            System.out.println("No ratings available!");
            return;
        }

        double total = 0;

        for (MovieReview m : movies.values()) {
            total += m.rating;
        }

        double average = total / movies.size();

        System.out.println("Average Movie Rating: "
                + average + "/5");
    }

    // Main Method
    public static void main(String[] args) {

        int choice = 0;

        do {
            try {
                System.out.println(
                    "\n===== MOVIE REVIEW AND RATING SYSTEM =====");

                System.out.println("1. Add Movie Review");
                System.out.println("2. Display All Reviews");
                System.out.println("3. Search Movie Review");
                System.out.println("4. Update Movie Review");
                System.out.println("5. Delete Movie Review");
                System.out.println("6. Search Reviews By Genre");
                System.out.println("7. Calculate Average Rating");
                System.out.println("8. Exit");

                System.out.print("Enter Choice: ");
                choice = sc.nextInt();

                switch (choice) {

                    case 1:
                        addReview();
                        break;

                    case 2:
                        displayReviews();
                        break;

                    case 3:
                        searchReview();
                        break;

                    case 4:
                        updateReview();
                        break;

                    case 5:
                        deleteReview();
                        break;

                    case 6:
                        searchByGenre();
                        break;

                    case 7:
                        averageRating();
                        break;

                    case 8:
                        System.out.println("Thank you!");
                        break;

                    default:
                        System.out.println("Invalid choice!");
                }

            } catch (MovieNotFoundException |
                     DuplicateMovieException |
                     InvalidRatingException e) {

                System.out.println("Error: " + e.getMessage());

            } catch (InputMismatchException e) {

                System.out.println("Please enter valid input!");
                sc.nextLine();

            } catch (Exception e) {

                System.out.println("Error: " + e.getMessage());
                sc.nextLine();
            }

        } while (choice != 8);

        sc.close();
    }
}




	
