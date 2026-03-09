import java.io.FileWriter;
import java.io.IOException;
import java.util.Map;

/**
 * Class representing an Elephant in the zoo
 * Elephants eat plants and have specific habitat cleaning procedures
 */
public class Elephant extends Animal {
    private static final double BASE_MEAL_SIZE = 10.0; // kg at age 20
    private static final double MEAL_SIZE_CHANGE_PER_AGE = 0.015; // kg per age difference
    private static final int REFERENCE_AGE = 20;
    
    /**
     * Constructor for Elephant
     * @param name name of the elephant
     * @param age age of the elephant
     */
    public Elephant(String name, int age) {
        super(name, age);
    }
    
    /**
     * Calculate the meal size for this elephant based on its age
     * @return the meal size in kg
     */
    private double calculateMealSize() {
        return BASE_MEAL_SIZE + (age - REFERENCE_AGE) * MEAL_SIZE_CHANGE_PER_AGE;
    }
    
    @Override
    public void feed(int meals, Map<String, Double> foodStock, String outputFile) 
            throws NotEnoughFoodException, IOException {
        
        double mealSize = calculateMealSize();
        double totalPlantNeeded = mealSize * meals;
        
        // Check if we have enough plants
        double availablePlant = foodStock.getOrDefault("Plant", 0.0);
        if (availablePlant < totalPlantNeeded) {
            throw new NotEnoughFoodException("Not enough Plant");
        }
        
        // Update food stock
        foodStock.put("Plant", availablePlant - totalPlantNeeded);
        
        // Append to output
        try (FileWriter writer = new FileWriter(outputFile, true)) {
            writer.write(name + " has been given " + String.format("%.3f", totalPlantNeeded) + " kgs assorted fruits and hay\n");
        }
    }
    
    @Override
    public void cleanHabitat(String personName, String outputFile) throws IOException {
        try (FileWriter writer = new FileWriter(outputFile, true)) {
            writer.write(personName + " started cleaning " + name + "'s habitat.\n");
            writer.write("Cleaning " + name + "'s habitat: Washing the water area.\n");
        }
    }
}