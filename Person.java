import java.io.FileWriter;
import java.io.IOException;
import java.util.Map;

/**
 * Abstract class representing a Person in the zoo system
 * All person types will extend this class
 */
public abstract class Person {
    protected String id;
    protected String name;
    
    /**
     * Constructor for Person
     * @param id unique identifier for the person
     * @param name name of the person
     */
    public Person(String id, String name) {
        this.id = id;
        this.name = name;
    }
    
    /**
     * Abstract method to visit an animal
     * @param animal the animal to visit
     * @param outputFile path to the output file
     * @throws IOException if there's an error writing to file
     */
    public abstract void visitAnimal(Animal animal, String outputFile) throws IOException;
    
    /**
     * Abstract method to feed an animal
     * @param animal the animal to feed
     * @param meals number of meals to feed
     * @param foodStock available food stock
     * @param outputFile path to the output file
     * @throws NotEnoughFoodException if there's not enough food
     * @throws IOException if there's an error writing to file
     * @throws UnauthorizedOperationException if the person is not authorized
     */
    public abstract void feedAnimal(Animal animal, int meals, Map<String, Double> foodStock, String outputFile) 
            throws NotEnoughFoodException, IOException, UnauthorizedOperationException;
    
    /**
     * Get the ID of the person
     * @return the ID
     */
    public String getId() {
        return id;
    }
    
    /**
     * Get the name of the person
     * @return the name
     */
    public String getName() {
        return name;
    }
    
    /**
     * Appends a line of text to the output file
     * @param outputFile path to the output file
     * @param text text to append
     * @throws IOException if there's an error writing to file
     */
    protected void appendToOutput(String outputFile, String text) throws IOException {
        try (FileWriter writer = new FileWriter(outputFile, true)) {
            writer.write(text + "\n");
        }
    }
}