import java.io.FileWriter;
import java.io.IOException;
import java.util.Map;

/**
 * Class representing a Lion in the zoo
 * Lions eat meat and have specific habitat cleaning procedures
 */
public class Lion extends Animal {
    private static final double BASE_MEAL_SIZE = 5.0; // kg at age 5
    private static final double MEAL_SIZE_CHANGE_PER_AGE = 0.05; // kg per age difference
    private static final int REFERENCE_AGE = 5;
    
    /**
     * Constructor for Lion
     * @param name name of the lion
     * @param age age of the lion
     */
    public Lion(String name, int age) {
        super(name, age);
    }
    
    /**
     * Calculate the meal size for this lion based on its age
     * @return the meal size in kg
     */
    private double calculateMealSize() {
        return BASE_MEAL_SIZE + (age - REFERENCE_AGE) * MEAL_SIZE_CHANGE_PER_AGE;
    }
    
    @Override
    public void feed(int meals, Map<String, Double> foodStock, String outputFile) 
            throws NotEnoughFoodException, IOException {
        
        double mealSize = calculateMealSize();
        double totalMeatNeeded = mealSize * meals;
        
        // Check if we have enough meat
        double availableMeat = foodStock.getOrDefault("Meat", 0.0);
        if (availableMeat < totalMeatNeeded) {
            throw new NotEnoughFoodException("Not enough Meat");
        }
        
        // Update food stock
        foodStock.put("Meat", availableMeat - totalMeatNeeded);
        
        // Append to output
        try (FileWriter writer = new FileWriter(outputFile, true)) {
            writer.write(name + " has been given " + String.format("%.3f", totalMeatNeeded) + " kgs of meat\n");
        }
    }
    
    @Override
    public void cleanHabitat(String personName, String outputFile) throws IOException {
        try (FileWriter writer = new FileWriter(outputFile, true)) {
            writer.write(personName + " started cleaning " + name + "'s habitat.\n");
            writer.write("Cleaning " + name + "'s habitat: Removing bones and refreshing sand.\n");
        }
    }
}