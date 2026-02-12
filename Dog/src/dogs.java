import java.util.ArrayList;
import java.util.List;

/*
Each Dog has:
- a name
- a feature vector (float[])

We compare a query vector to each dog using Euclidean distance.
Smaller distance = more similar.
*/

public class dogs {

    public static void main(String[] args) {

        // 1️⃣ Store dogs in a simple list
        List<Dog> dogs = new ArrayList<>();

        dogs.add(new Dog("Milo", new float[]{0.1f, 0.8f, 0.3f, 0.6f}));
        dogs.add(new Dog("Bea",  new float[]{0.5f, 0.2f, 0.3f, 0.3f}));
        dogs.add(new Dog("Ed",   new float[]{0.8f, 0.1f, 0.1f, 0.4f}));

        // 2️⃣ Query vector
        float[] query = {0.15f, 0.75f, 0.35f, 0.55f};

        System.out.println("Query Vector:");
        printVector(query);

        // 3️⃣ Compare query to each dog
        System.out.println("\nSimilarity Results:");
        for (Dog dog : dogs) {
            double distance = euclideanDistance(query, dog.vector); // vector is also a float array[]
            System.out.printf("Dog: %s, Distance: %.4f%n",
                    dog.name, distance);
        }

        System.out.println("\nSmaller distance = more similar");
    }

    // ---------------- Helper Methods ----------------

    // Euclidean distance between two vectors
    private static double euclideanDistance(float[] a, float[] b) {
        double sum = 0.0;
        for (int i = 0; i < a.length; i++) {
            double diff = a[i] - b[i];
            sum += diff * diff;
        }
        return Math.sqrt(sum);
    }

    private static void printVector(float[] v) {
        System.out.print("[ ");
        for (float x : v) {
            System.out.printf("%.2f ", x);
        }
        System.out.println("]");
    }

    // ---------------- Data Class ----------------

    static class Dog {
        String name;
        float[] vector;

        Dog(String name, float[] vector) {
            this.name = name;
            this.vector = vector; // defined in here
        }
    }
}
