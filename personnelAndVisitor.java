import java.io.IOException;
import java.util.Map;

/**
 * Class representing Personnel in the zoo
 * Personnel can feed animals and clean their habitats
 */
class Personnel extends Person {
    /**
     * Constructor for Personnel
     * @param id unique identifier for the personnel
     * @param name name of the personnel
     */
    public Personnel(String id, String name) {
        super(id, name);
    }

    @Override
    public void visitAnimal(Animal animal, String outputFile) throws IOException {
        appendToOutput(outputFile, name + " attempts to clean " + animal.getName() + "'s habitat.");
        animal.cleanHabitat(name, outputFile);
    }

    @Override
    public void feedAnimal(Animal animal, int meals, Map<String, Double> foodStock, String outputFile) 
            throws NotEnoughFoodException, IOException {
        appendToOutput(outputFile, name + " attempts to feed " + animal.getName() + ".");
        animal.feed(meals, foodStock, outputFile);
    }
}

/**
 * Class representing a Visitor in the zoo
 * Visitors can visit animals but cannot feed them or clean habitats
 */
class Visitor extends Person {
    /**
     * Constructor for Visitor
     * @param id unique identifier for the visitor
     * @param name name of the visitor
     */
    public Visitor(String id, String name) {
        super(id, name);
    }

    @Override
    public void visitAnimal(Animal animal, String outputFile) throws IOException {
        appendToOutput(outputFile, name + " tried  to register for a visit to " + animal.getName() + ".");
        appendToOutput(outputFile, name + " successfully visited " + animal.getName() + ".");
    }

    @Override
    public void feedAnimal(Animal animal, int meals, Map<String, Double> foodStock, String outputFile)
            throws UnauthorizedOperationException, IOException {
        appendToOutput(outputFile, name + " tried to feed " + animal.getName() + ".");
        throw new UnauthorizedOperationException("Visitors do not have the authority to feed animals.");
    }
}