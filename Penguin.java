import java.io.FileWriter;
import java.io.IOException;
import java.util.Map;

/**
 * Class representing a Penguin in the zoo
 * Penguins eat fish and have specific habitat cleaning procedures
 */
public class Penguin extends Animal {
    private static final double BASE_MEAL_SIZE = 3.0; // kg at age 4
    private static final double MEAL_SIZE_CHANGE_PER_AGE = 0.04; // kg per age difference
    private static final int REFERENCE_AGE = 4;
    
    /**
     * Constructor for Penguin
     * @param name name of the penguin
     * @param age age of the penguin
     */
    public Penguin(String name, int age) {
        super(name, age);
    }
    
    /**
     * Calculate the meal size for this penguin based on its age
     * @return the meal size in kg
     */
    private double calculateMealSize() {
        return BASE_MEAL_SIZE + (age - REFERENCE_AGE) * MEAL_SIZE_CHANGE_PER_AGE;
    }
    
    @Override
    public void feed(int meals, Map<String, Double> foodStock, String outputFile) 
            throws NotEnoughFoodException, IOException {
        
        double mealSize = calculateMealSize();
        double totalFishNeeded = mealSize * meals;
        
        // Check if we have enough fish
        double availableFish = foodStock.getOrDefault("Fish", 0.0);
        if (availableFish < totalFishNeeded) {
            throw new NotEnoughFoodException("Not enough Fish");
        }
        
        // Update food stock
        foodStock.put("Fish", availableFish - totalFishNeeded);
        
        // Append to output
        try (FileWriter writer = new FileWriter(outputFile, true)) {
            writer.write(name + " has been given " + String.format("%.3f", totalFishNeeded) + " kgs of various kinds of fish\n");
        }
    }
    
    @Override
    public void cleanHabitat(String personName, String outputFile) throws IOException {
        try (FileWriter writer = new FileWriter(outputFile, true)) {
            writer.write(personName + " started cleaning " + name + "'s habitat.\n");
            writer.write("Cleaning " + name + "'s habitat: Replenishing ice and scrubbing walls.\n");
        }
    }
}