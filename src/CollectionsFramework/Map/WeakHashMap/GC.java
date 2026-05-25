package com.engineeringdigest.collectionframework;

import java.lang.ref.WeakReference;

public class GC {
    public static void main(String[] args) {
        // Create a WeakReference to a new Phone object.
        // WeakReference means the object can be garbage collected
        // if no strong references exist pointing to it.
        WeakReference<Phone> phoneWeakReference = new WeakReference<>(new Phone("Apple", "16 pro max"));

        // At this point, the Phone object is created and accessible.
        // Calling get() on the WeakReference returns the Phone object.
        System.out.println(phoneWeakReference.get());

        // Suggest the JVM to run Garbage Collector.
        // Note: System.gc() is only a request, not a guarantee.
        System.gc();

        try {
            // Sleep for 10 seconds to give the Garbage Collector time to run.
            Thread.sleep(10000);
        } catch (Exception ignored) {
            // Exception ignored since it's not critical here.
        }

        // After GC, if the Phone object was collected,
        // get() will return null. Otherwise, it may still print the object.
        System.out.println(phoneWeakReference.get());
    }
}

class Phone {
    String brand;
    String model;

    // Constructor to initialize Phone object with brand and model.
    public Phone(String brand, String model) {
        this.brand = brand;
        this.model = model;
    }

    // Override toString() to print Phone details in a readable format.
    @Override
    public String toString() {
        return "Phone{" +
                "brand='" + brand + '\'' +
                ", model='" + model + '\'' +
                '}';
    }
}
