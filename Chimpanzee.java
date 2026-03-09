import java.io.FileWriter;
import java.io.IOException;
import java.util.Map;

/**
 * Class representing a Chimpanzee in the zoo
 * Chimpanzees eat both meat and plants and have specific habitat cleaning procedures
 */
public class Chimpanzee extends Animal {
    private static final double BASE_MEAL_SIZE = 3.0; // kg of each food type at age 10
    private static final double MEAL_SIZE_CHANGE_PER_AGE = 0.025; // kg per age difference
    private static final int REFERENCE_AGE = 10;
    
    /**
     * Constructor for Chimpanzee
     * @param name name of the chimpanzee
     * @param age age of the chimpanzee
     */
    public Chimpanzee(String name, int age) {
        super(name, age);
    }
    
    /**
     * Calculate the meal size for each food type for this chimpanzee based on its age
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
        double totalPlantNeeded = mealSize * meals;
        
        // Check if we have enough meat and plants
        double availableMeat = foodStock.getOrDefault("Meat", 0.0);
        if (availableMeat < totalMeatNeeded) {
            throw new NotEnoughFoodException("Not enough Meat");
        }
        
        double availablePlant = foodStock.getOrDefault("Plant", 0.0);
        if (availablePlant < totalPlantNeeded) {
            throw new NotEnoughFoodException("Not enough Plant");
        }
        
        // Update food stock
        foodStock.put("Meat", availableMeat - totalMeatNeeded);
        foodStock.put("Plant", availablePlant - totalPlantNeeded);
        
        // Append to output
        try (FileWriter writer = new FileWriter(outputFile, true)) {
            writer.write(name + " has been given " + String.format("%.3f", totalMeatNeeded) + " kgs of meat and " + 
                         String.format("%.3f", totalPlantNeeded) + " kgs of leaves\n");
        }
    }
    
    @Override
    public void cleanHabitat(String personName, String outputFile) throws IOException {
        try (FileWriter writer = new FileWriter(outputFile, true)) {
            writer.write(personName + " started cleaning " + name + "'s habitat.\n");
            writer.write("Cleaning " + name + "'s habitat: Sweeping the enclosure and replacing branches.\n");
        }
    }
}