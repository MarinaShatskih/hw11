public class MovieManager {
    private String[] movies;
    private int currentIndex = 0;
    private int limit;

    public MovieManager() {
        this.movies = new String[10];
        this.limit = 5;
    }

    public MovieManager(int size) {
        this.movies = new String[size];
        this.limit = 5;
    }

    public void addMovie(String movie) {
        if (currentIndex < movies.length) {
            movies[currentIndex] = movie;
            currentIndex++;
        } else {
            System.out.println("Достигнут лимит фильмов");
        }
    }

    public String[] findAll() {
        String[] result = new String[currentIndex];
        System.arraycopy(movies, 0, result, 0, currentIndex);
        return result;
    }

    public String[] findLast() {
        int resultLength = Math.min(limit, currentIndex);
        String[] result = new String[resultLength];
        for (int i = 0; i < resultLength; i++) {
            result[i] = movies[currentIndex - 1 - i];
        }
        return result;
    }
}