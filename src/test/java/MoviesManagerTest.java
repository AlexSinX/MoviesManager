import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;

public class MoviesManagerTest {

    @Test
    void testAddOneMovie() {
        MoviesManager manager = new MoviesManager();
        manager.add("Фильм 1");

        String[] expected = {"Фильм 1"};
        String[] actual = manager.findAll();

        Assertions.assertArrayEquals(expected, actual);
    }

    @Test
    void testAddMultipleMovies() {
        MoviesManager manager = new MoviesManager();
        manager.add("Фильм 1");
        manager.add("Фильм 2");
        manager.add("Фильм 3");

        String[] expected = {"Фильм 1", "Фильм 2", "Фильм 3"};
        String[] actual = manager.findAll();

        Assertions.assertArrayEquals(expected, actual);
    }

    @Test
    void testFindAllWithEmptyManager() {
        MoviesManager manager = new MoviesManager();

        String[] expected = {};
        String[] actual = manager.findAll();

        Assertions.assertArrayEquals(expected, actual);
    }

    @Test
    void testFindLastWithDefaultLimit() {
        MoviesManager manager = new MoviesManager();

        // Добавляем 7 фильмов (больше лимита по умолчанию = 5)
        manager.add("Фильм 1");
        manager.add("Фильм 2");
        manager.add("Фильм 3");
        manager.add("Фильм 4");
        manager.add("Фильм 5");
        manager.add("Фильм 6");
        manager.add("Фильм 7");

        String[] expected = {"Фильм 3", "Фильм 4", "Фильм 5", "Фильм 6", "Фильм 7"};
        String[] actual = manager.findLast();

        Assertions.assertArrayEquals(expected, actual);
    }

    @Test
    void testFindLastWithCustomLimit() {
        MoviesManager manager = new MoviesManager(3);

        manager.add("Фильм 1");
        manager.add("Фильм 2");
        manager.add("Фильм 3");
        manager.add("Фильм 4");
        manager.add("Фильм 5");

        String[] expected = {"Фильм 3", "Фильм 4", "Фильм 5"};
        String[] actual = manager.findLast();

        Assertions.assertArrayEquals(expected, actual);
    }

    @Test
    void testFindLastWhenMoviesLessThanLimit() {
        MoviesManager manager = new MoviesManager(10);

        manager.add("Фильм 1");
        manager.add("Фильм 2");
        manager.add("Фильм 3");

        String[] expected = {"Фильм 1", "Фильм 2", "Фильм 3"};
        String[] actual = manager.findLast();

        Assertions.assertArrayEquals(expected, actual);
    }

    @Test
    void testFindLastWithEmptyManager() {
        MoviesManager manager = new MoviesManager();

        String[] expected = {};
        String[] actual = manager.findLast();

        Assertions.assertArrayEquals(expected, actual);
    }

    @Test
    void testFindLastWithZeroLimit() {
        MoviesManager manager = new MoviesManager(0);

        manager.add("Фильм 1");
        manager.add("Фильм 2");

        String[] expected = {};
        String[] actual = manager.findLast();

        Assertions.assertArrayEquals(expected, actual);
    }

    @Test
    void testFindAllReturnsAllMovies() {
        MoviesManager manager = new MoviesManager(3);

        manager.add("Фильм 1");
        manager.add("Фильм 2");
        manager.add("Фильм 3");
        manager.add("Фильм 4");

        String[] expected = {"Фильм 1", "Фильм 2", "Фильм 3", "Фильм 4"};
        String[] actual = manager.findAll();

        Assertions.assertArrayEquals(expected, actual);
    }

    @Test
    void testDefaultConstructor() {
        MoviesManager manager = new MoviesManager();

        // Добавляем 6 фильмов
        for (int i = 1; i <= 6; i++) {
            manager.add("Фильм " + i);
        }

        // Должны получить последние 5 (лимит по умолчанию)
        String[] expected = {"Фильм 2", "Фильм 3", "Фильм 4", "Фильм 5", "Фильм 6"};
        String[] actual = manager.findLast();

        Assertions.assertArrayEquals(expected, actual);
    }

    @Test
    void testParameterizedConstructor() {
        int customLimit = 7;
        MoviesManager manager = new MoviesManager(customLimit);

        // Добавляем 10 фильмов
        for (int i = 1; i <= 10; i++) {
            manager.add("Фильм " + i);
        }

        // Должны получить последние 7
        String[] expected = {"Фильм 4", "Фильм 5", "Фильм 6", "Фильм 7", "Фильм 8", "Фильм 9", "Фильм 10"};
        String[] actual = manager.findLast();

        Assertions.assertArrayEquals(expected, actual);
    }
}