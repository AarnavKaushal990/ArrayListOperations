import java.util.ArrayList;

public class ArrayListOperations {
    public static void main(String[] args) {

        // Create ArrayList
        ArrayList<String> laptops = new ArrayList<>();

        // Add elements
        laptops.add("Dell");
        laptops.add("HP");
        laptops.add("Lenovo");
        laptops.add("Asus");

        System.out.println("Original List: " + laptops);

        // Access element
        System.out.println("First Laptop: " + laptops.get(0));

        // Update element
        laptops.set(1, "Acer");
        System.out.println("After Update: " + laptops);

        // Remove element
        laptops.remove("Lenovo");
        System.out.println("After Remove: " + laptops);

        // Check if element exists
        System.out.println("Contains Dell? " + laptops.contains("Dell"));

        // Size of ArrayList
        System.out.println("Size: " + laptops.size());

        // Traverse ArrayList
        System.out.println("All Laptops:");
        for (String laptop : laptops) {
            System.out.println(laptop);
        }

        // Clear ArrayList
        laptops.clear();
        System.out.println("After Clear: " + laptops);
    }
}