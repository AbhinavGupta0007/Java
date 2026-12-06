
import java.util.LinkedHashMap;
import java.util.Map;

// Class responsible for managing cache
class CacheManager {

    // Encapsulation: private cache
    private final Map<Integer, String> cache = new LinkedHashMap<>();

    // Method to add data to cache
    public boolean addToCache(Integer key, String value) {

        if (key == null || key <= 0) {
            System.out.println("Invalid cache key.");
            return false;
        }

        if (value == null || value.trim().isEmpty()) {
            System.out.println("Invalid cache value.");
            return false;
        }

        cache.put(key, value.trim());
        return true;
    }

    // Method to retrieve cached data
    public String getFromCache(Integer key) {

        if (key == null) {
            return null;
        }

        return cache.get(key);
    }

    // Method to display all cached entries
    public void displayCache() {

        if (cache.isEmpty()) {
            System.out.println("Cache is empty.");
            return;
        }

        System.out.println("\nCached entries:");

        for (Map.Entry<Integer, String> entry : cache.entrySet()) {

            System.out.println(
                entry.getKey() + " = " + entry.getValue()
            );
        }

        System.out.println("Total entries: " + cache.size());
    }

    // Method to check whether a key exists
    public boolean containsKey(Integer key) {

        if (key == null) {
            return false;
        }

        return cache.containsKey(key);
    }

    // Method to remove cached data
    public boolean removeFromCache(Integer key) {

        if (key == null || !cache.containsKey(key)) {
            return false;
        }

        cache.remove(key);
        return true;
    }

    // Method to return cache size
    public int getCacheSize() {
        return cache.size();
    }
}

// Main class
public class App {

    public static void main(String[] args) {

        CacheManager manager = new CacheManager();

        // Adding entries
        manager.addToCache(101, "Laptop");
        manager.addToCache(102, "Mobile");
        manager.addToCache(103, "Keyboard");
        manager.addToCache(104, "Mouse");

        // Demonstrating duplicate key
        manager.addToCache(102, "Tablet");

        // Testing invalid inputs
        manager.addToCache(null, "Monitor");
        manager.addToCache(105, "   ");

        // Display cache
        manager.displayCache();

        // Retrieve an entry
        System.out.println(
            "\nValue for key 102: " + manager.getFromCache(102)
        );

        // Check whether key exists
        System.out.println(
            "Does key 103 exist? " + manager.containsKey(103)
        );

        // Remove an entry
        manager.removeFromCache(103);

        System.out.println("\nAfter removing key 103:");
        manager.displayCache();
    }
}
