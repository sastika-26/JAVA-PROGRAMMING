import java.util.*;

public class movie_watchlist {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        List<String> movies = new ArrayList<>();

        movies.add("Vikram");
        movies.add("Jailer");
        movies.add("Leo");
        movies.add("Master");

        System.out.println("Initial Watchlist: " + movies);

        // Add a new movie
        System.out.print("Enter movie name: ");
        String name = sc.nextLine();

        System.out.print("Enter index to add: ");
        int index = sc.nextInt();
        sc.nextLine();

        if (index >= 0 && index <= movies.size()) {
            movies.add(index, name);
        } else {
            System.out.println("Invalid Index!");
        }

        // Remove a movie
        System.out.print("Enter movie name to remove: ");
        String removeName = sc.nextLine();

        movies.remove(removeName);

        // Check movie availability
        System.out.print("Enter movie name to search: ");
        String search = sc.nextLine();

        if (movies.contains(search)) {
            System.out.println("Movie is present");
        } else {
            System.out.println("Movie is not present");
        }

        // Get movie at a particular index
        System.out.print("Enter index to display: ");
        int pos = sc.nextInt();

        if (pos >= 0 && pos < movies.size()) {
            System.out.println("Movie: " + movies.get(pos));
        } else {
            System.out.println("Invalid Index!");
        }

        // Sort movies
        Collections.sort(movies);

        System.out.println("Final Watchlist: " + movies);
        System.out.println("Total Movies: " + movies.size());

        sc.close();
    }
}