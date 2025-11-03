class Movie {
    String title;
    double imdbRating;
    
    Movie(String title, double imdbRating) {
        this.title = title;
        this.imdbRating = imdbRating;
    }
}

public class MovieQuickSort {

    public static void quickSort(Movie[] movies, int low, int high) {
        if (low < high) {
            int pivotIndex = partition(movies, low, high);
            quickSort(movies, low, pivotIndex - 1);  
            quickSort(movies, pivotIndex + 1, high); 
        }
    }

    private static int partition(Movie[] movies, int low, int high) {
        double pivot = movies[high].imdbRating;  
        int i = low - 1;

        for (int j = low; j < high; j++) {
            if (movies[j].imdbRating <= pivot) {
                i++;
                Movie temp = movies[i];
                movies[i] = movies[j];
                movies[j] = temp;
            }
        }

        Movie temp = movies[i + 1];
        movies[i + 1] = movies[high];
        movies[high] = temp;

        return i + 1;
    }

    public static void main(String[] args) {
        Movie[] movies = {
            new Movie("Movie A", 8.2),
            new Movie("Movie B", 6.5),
            new Movie("Movie C", 9.0),
            new Movie("Movie D", 7.3),
            new Movie("Movie E", 8.7)
        };

        System.out.println("Before Sorting:");
        for (Movie m : movies) {
            System.out.println(m.title + " - " + m.imdbRating);
        }

        quickSort(movies, 0, movies.length - 1);

        System.out.println("\nAfter Sorting (by IMDB rating):");
        for (Movie m : movies) {
            System.out.println(m.title + " - " + m.imdbRating);
        }
    }
}
