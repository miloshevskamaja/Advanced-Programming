package Exam.zad24;

import java.util.*;
import java.util.stream.Collectors;

class Movie{
    String title;
    List<Integer> ratings;

    public Movie(String title, int[] ratings) {
        this.title = title;
        this.ratings=new ArrayList<>();
        for(int i:ratings){
            this.ratings.add(i);
        }
    }
    public double calculateRating(){
        return ratings.stream().mapToDouble(i->i).average().getAsDouble();
    }

    public String getTitle() {
        return title;
    }
    public Integer getSize(){
        return ratings.size();
    }
    public double calculateCoef(int maxSize){
        return (calculateRating()*getSize())/maxSize;
    }

    @Override
    public String toString() {
        return String.format("%s (%.2f) of %d ratings", title,calculateRating(),getSize());
    }
}

class MoviesList{
    List<Movie> movies;

    public MoviesList() {
        this.movies=new ArrayList<>();
    }
     public void addMovie(String title, int[] ratings){
        movies.add(new Movie(title, ratings));
    }
    public List<Movie> top10ByAvgRating(){
        Comparator<Movie> comparator = Comparator.comparing(Movie::calculateRating).reversed().thenComparing(Movie::getTitle);
        return movies.stream().sorted(comparator).limit(10).collect(Collectors.toList());
    }
    public List<Movie> top10ByRatingCoef(){
        int maxNum = movies.stream().mapToInt(Movie::getSize).max().getAsInt();
        return movies.stream().sorted(Comparator.comparingDouble((Movie m)->m.calculateCoef(maxNum)).reversed().thenComparing(Movie::getTitle)).limit(10).collect(Collectors.toList());
    }
}

public class MoviesTest {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        MoviesList moviesList = new MoviesList();
        int n = scanner.nextInt();
        scanner.nextLine();
        for (int i = 0; i < n; ++i) {
            String title = scanner.nextLine();
            int x = scanner.nextInt();
            int[] ratings = new int[x];
            for (int j = 0; j < x; ++j) {
                ratings[j] = scanner.nextInt();
            }
            scanner.nextLine();
            moviesList.addMovie(title, ratings);
        }
        scanner.close();
        List<Movie> movies = moviesList.top10ByAvgRating();
        System.out.println("=== TOP 10 BY AVERAGE RATING ===");
        for (Movie movie : movies) {
            System.out.println(movie);
        }
        movies = moviesList.top10ByRatingCoef();
        System.out.println("=== TOP 10 BY RATING COEFFICIENT ===");
        for (Movie movie : movies) {
            System.out.println(movie);
        }
    }
}

// vashiot kod ovde