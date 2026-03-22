import java.util.*;

class Movie implements Comparable<Movie> {
    String title;
    String director;
    double rating;

    Movie(String title, String director, double rating) {
        this.title = title;
        this.director = director;
        this.rating = rating;
    }

    @Override
    public int compareTo(Movie o) {
        return this.title.compareTo(o.title); // ordonare alfabetic după titlu
    }

    @Override
    public String toString() {
        return title + " | " + director + " | Rating: " + rating;
    }

    @Override
    public int hashCode() {
        return title.hashCode();
    }

    @Override
    public boolean equals(Object obj) {
        if(this == obj) return true;
        if(obj == null || getClass() != obj.getClass()) return false;
        Movie other = (Movie) obj;
        return this.title.equals(other.title);
    }
}

public class MovieCollectionsDemo {
    public static void main(String[] args) {
        List<Movie> movies = Arrays.asList(
                new Movie("Inception", "Nolan", 9.0),
                new Movie("Interstellar", "Nolan", 8.5),
                new Movie("Avatar", "Cameron", 7.8),
                new Movie("Titanic", "Cameron", 8.2),
                new Movie("The Dark Knight", "Nolan", 9.1)
        );

        System.out.println("=== HashSet ===");
        HashSet<Movie> hashSet = new HashSet<>(movies);
        for(Movie m : hashSet) if(m.rating > 8) System.out.println(m);

        System.out.println("\n=== LinkedHashSet ===");
        LinkedHashSet<Movie> linkedSet = new LinkedHashSet<>(movies);
        for(Movie m : linkedSet) if(m.rating > 8) System.out.println(m);

        System.out.println("\n=== TreeSet ===");
        TreeSet<Movie> treeSet = new TreeSet<>(movies);
        for(Movie m : treeSet) if(m.rating > 8) System.out.println(m);

        System.out.println("\n=== HashMap ===");
        HashMap<String, Movie> hashMap = new HashMap<>();
        for(int i = 0; i < movies.size(); i++) hashMap.put("M" + (i+1), movies.get(i));
        for(Movie m : hashMap.values()) if(m.rating > 8) System.out.println(m);

        System.out.println("\n=== LinkedHashMap ===");
        LinkedHashMap<String, Movie> linkedMap = new LinkedHashMap<>();
        for(int i = 0; i < movies.size(); i++) linkedMap.put("M" + (i+1), movies.get(i));
        for(Movie m : linkedMap.values()) if(m.rating > 8) System.out.println(m);

        System.out.println("\n=== TreeMap ===");
        TreeMap<String, Movie> treeMap = new TreeMap<>();
        for(int i = 0; i < movies.size(); i++) treeMap.put("M" + (i+1), movies.get(i));
        for(Movie m : treeMap.values()) if(m.rating > 8) System.out.println(m);
    }
}
