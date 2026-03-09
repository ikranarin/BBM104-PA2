import java.io.IOException;
import java.util.Map;

/**
 * Abstract class representing an Animal in the zoo
 * All animal types will extend this class
 */
public abstract class Animal {
    protected String name;
    protected int age;
    
    /**
     * Constructor for Animal
     * @param name name of the animal
     * @param age age of the animal
     */
    public Animal(String name, int age) {
        this.name = name;
        this.age = age;
    }
    
    /**
     * Abstract method to feed the animal
     * @param meals number of meals to feed
     * @param foodStock available food stock
     * @param outputFile path to the output file
     * @throws NotEnoughFoodException if there's not enough food
     * @throws IOException if there's an error writing to file
     */
    public abstract void feed(int meals, Map<String, Double> foodStock, String outputFile) 
            throws NotEnoughFoodException, IOException;
    
    /**
     * Abstract method to clean the animal's habitat
     * @param personName name of the person cleaning
     * @param outputFile path to the output file
     * @throws IOException if there's an error writing to file
     */
    public abstract void cleanHabitat(String personName, String outputFile) throws IOException;
    
    /**
     * Get the name of the animal
     * @return the name
     */
    public String getName() {
        return name;
    }
    
    /**
     * Get the age of the animal
     * @return the age
     */
    public int getAge() {
        return age;
    }
}