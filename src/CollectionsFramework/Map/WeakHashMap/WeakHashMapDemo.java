package CollectionsFramework.Map.WeakHashMap;

import java.util.Map;
import java.util.WeakHashMap;

public class WeakHashMapDemo {
    public static void main(String[] args) {
        // WeakHashMap is a special Map implementation where
        // keys are stored as WeakReferences.
        // If a key object has no strong references elsewhere,
        // it becomes eligible for garbage collection and its entry
        // will be automatically removed from the map.
        WeakHashMap<String, Image> imageCache = new WeakHashMap<>();

        // Load some entries into the cache
        loadCache(imageCache);

        // Print the cache contents before GC
        System.out.println(imageCache);

        // Suggest JVM to run Garbage Collector
        System.gc();

        // Simulate application running for 10 seconds
        simulateApplicationRunning();

        // Print cache contents after GC
        // Some entries may be cleared if their keys were collected
        System.out.println("Cache after running (some entries may be cleared): " + imageCache);


    }

    // Method to load entries into the cache
    public static void loadCache(Map<String, Image> imageCache) {
        // Using 'new String()' ensures unique String objects
        // instead of reusing String literals from the pool.
        // This makes them eligible for GC when no strong references exist.
        String k1 = new String("img1");
        String k2 = new String("img2");

        // Put entries into the WeakHashMap
        imageCache.put(k1, new Image("Image 1"));
        imageCache.put(k2, new Image("Image 2"));
    }

    // Simulates application running by pausing execution
    private static void simulateApplicationRunning() {
        try {
            System.out.println("Simulating application running...");
            Thread.sleep(10000); // Sleep for 10 seconds
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}

// Simple Image class used as values in the cache
class Image {
    private String name;

    public Image(String name) {
        this.name = name;
    }

    // Override toString() to print image name
    @Override
    public String toString() {
        return name;
    }
}
