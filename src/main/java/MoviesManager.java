public class MoviesManager {
    private final int limit;
    private String[] movies = new String[0];

    public MoviesManager() {
        this.limit = 5;
    }

    public MoviesManager(int limit) {
        this.limit = limit;
    }

    public void add(String movie) {
        String[] tmp = new String[movies.length + 1];  // Исправлено
        for (int i = 0; i < movies.length; i++) {
            tmp[i] = movies[i];
        }
        tmp[tmp.length - 1] = movie;
        movies = tmp;
    }

    public String[] findAll() {
        return movies;
    }

    public String[] findLast() {
        int resultLength = Math.min(movies.length, limit);  // Добавлена ;
        String[] tmp = new String[resultLength];
        for (int i = 0; i < tmp.length; i++) {
            // Исправлено: теперь последние фильмы идут в правильном порядке
            // (от новых к старым, но без переворота)
            tmp[i] = movies[movies.length - resultLength + i];
        }
        return tmp;
    }
}