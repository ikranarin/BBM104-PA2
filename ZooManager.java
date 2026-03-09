import java.io.*;
import java.util.*;

/**
 * Class responsible for managing the zoo operations
 * Handles initialization of animals, persons, foods and processing commands
 */
public class ZooManager {
    private Map<String, Animal> animals;
    private Map<String, Person> persons;
    private Map<String, Double> foodStock;
    
    /**
     * Constructor initializes the data structures
     */
    public ZooManager() {
        animals = new HashMap<>();
        persons = new HashMap<>();
        foodStock = new HashMap<>();
    }
    
    /**
     * Initializes animals from a file
     * @param filePath path to the animals file
     * @param outputFile path to the output file
     * @throws IOException if there's an error reading from or writing to files
     */
    public void initializeAnimals(String filePath, String outputFile) throws IOException {
        appendToOutput(outputFile, "***********************************");
        appendToOutput(outputFile, "***Initializing Animal information***");
        
        try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.trim().split(",");
                if (parts.length == 3) {
                    String type = parts[0];
                    String name = parts[1];
                    int age = Integer.parseInt(parts[2]);
                    
                    Animal animal = null;
                    switch (type) {
                        case "Lion":
                            animal = new Lion(name, age);
                            break;
                        case "Elephant":
                            animal = new Elephant(name, age);
                            break;
                        case "Penguin":
                            animal = new Penguin(name, age);
                            break;
                        case "Chimpanzee":
                            animal = new Chimpanzee(name, age);
                            break;
                        default:
                            System.out.println("Unknown animal type: " + type);
                            continue;
                    }
                    
                    animals.put(name, animal);
                    appendToOutput(outputFile, "Added new " + type + " with name " + name + " aged " + age + ".");
                }
            }
        }
    }
    
    /**
     * Initializes persons from a file
     * @param filePath path to the persons file
     * @param outputFile path to the output file
     * @throws IOException if there's an error reading from or writing to files
     */
    public void initializePersons(String filePath, String outputFile) throws IOException {
        appendToOutput(outputFile, "***********************************");
        appendToOutput(outputFile, "***Initializing Visitor and Personnel information***");
        
        try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.trim().split(",");
                if (parts.length == 3) {
                    String type = parts[0];
                    String name = parts[1];
                    String id = parts[2];
                    
                    Person person = null;
                    switch (type) {
                        case "Visitor":
                            person = new Visitor(id, name);
                            break;
                        case "Personnel":
                            person = new Personnel(id, name);
                            break;
                        default:
                            System.out.println("Unknown person type: " + type);
                            continue;
                    }
                    
                    persons.put(id, person);
                    appendToOutput(outputFile, "Added new " + type + " with id " + id + " and name " + name + ".");
                }
            }
        }
    }
    
    /**
     * Initializes food stock from a file
     * @param filePath path to the foods file
     * @param outputFile path to the output file
     * @throws IOException if there's an error reading from or writing to files
     */
    public void initializeFoods(String filePath, String outputFile) throws IOException {
        appendToOutput(outputFile, "***********************************");
        appendToOutput(outputFile, "***Initializing Food Stock***");
        
        try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.trim().split(",");
                if (parts.length == 2) {
                    String type = parts[0];
                    double amount = Double.parseDouble(parts[1]);
                    
                    foodStock.put(type, amount);
                    appendToOutput(outputFile, "There are " + String.format("%.3f", amount) + " kg of " + type + " in stock");
                }
            }
        }
    }
    
    /**
     * Processes commands from a file
     * @param filePath path to the commands file
     * @param outputFile path to the output file
     * @throws IOException if there's an error reading from or writing to files
     */
    public void processCommands(String filePath, String outputFile) throws IOException {
        try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
            String line;
            while ((line = reader.readLine()) != null) {
                appendToOutput(outputFile, "***********************************");
                appendToOutput(outputFile, "***Processing new Command***");
                
                try {
                    String[] parts = line.trim().split(",");
                    String command = parts[0];
                    
                    switch (command) {
                        case "List Food Stock":
                            listFoodStock(outputFile);
                            break;
                        case "Animal Visitation":
                            if (parts.length == 3) {
                                String personId = parts[1];
                                String animalName = parts[2];
                                visitAnimal(personId, animalName, outputFile);
                            }
                            break;
                        case "Feed Animal":
                            if (parts.length == 4) {
                                String personId = parts[1];
                                String animalName = parts[2];
                                try {
                                    int meals = Integer.parseInt(parts[3]);
                                    feedAnimal(personId, animalName, meals, outputFile);
                                } catch (NumberFormatException e) {
                                    appendToOutput(outputFile, "Error processing command: " + line);
                                    appendToOutput(outputFile, "Error:For input string: \"" + parts[3] + "\"");
                                }
                            }
                            break;
                        default:
                            appendToOutput(outputFile, "Unknown command: " + command);
                    }
                } catch (PersonNotFoundException e) {
                    appendToOutput(outputFile, "Error: " + e.getMessage());
                } catch (AnimalNotFoundException e) {
                    appendToOutput(outputFile, "Error: " + e.getMessage());
                } catch (UnauthorizedOperationException e) {
                    appendToOutput(outputFile, "Error: " + e.getMessage());
                } catch (NotEnoughFoodException e) {
                    appendToOutput(outputFile, "Error: " + e.getMessage());
                } catch (Exception e) {
                    appendToOutput(outputFile, "Error: " + e.getMessage());
                }
            }
        }
    }
    
    /**
     * Lists all food stock
     * @param outputFile path to the output file
     * @throws IOException if there's an error writing to file
     */
    private void listFoodStock(String outputFile) throws IOException {
        appendToOutput(outputFile, "Listing available Food Stock:");
        
        // Define the specific order for food types
        List<String> orderedFoodTypes = Arrays.asList("Plant", "Fish", "Meat");
        
        for (String foodType : orderedFoodTypes) {
            if (foodStock.containsKey(foodType)) {
                appendToOutput(outputFile, foodType + ": " + String.format("%.3f", foodStock.get(foodType)) + " kgs");
            }
        }
    }
    
    /**
     * Handles animal visitation by a person
     * @param personId ID of the person visiting
     * @param animalName name of the animal to visit
     * @param outputFile path to the output file
     * @throws IOException if there's an error writing to file
     * @throws PersonNotFoundException if the person doesn't exist
     * @throws AnimalNotFoundException if the animal doesn't exist
     */
    private void visitAnimal(String personId, String animalName, String outputFile) 
            throws IOException, PersonNotFoundException, AnimalNotFoundException {
        
        Person person = persons.get(personId);
        if (person == null) {
            throw new PersonNotFoundException("There are no visitors or personnel with the id " + personId);
        }
        
        Animal animal = animals.get(animalName);
        if (animal == null) {
            throw new AnimalNotFoundException("There are no animals with the name " + animalName + ".");
        }
        
        person.visitAnimal(animal, outputFile);
    }
    
    /**
     * Handles feeding an animal by a person
     * @param personId ID of the person feeding
     * @param animalName name of the animal to feed
     * @param meals number of meals to feed
     * @param outputFile path to the output file
     * @throws IOException if there's an error writing to file
     * @throws PersonNotFoundException if the person doesn't exist
     * @throws AnimalNotFoundException if the animal doesn't exist
     * @throws NotEnoughFoodException if there's not enough food
     * @throws UnauthorizedOperationException if the person is not authorized
     */
    private void feedAnimal(String personId, String animalName, int meals, String outputFile) 
            throws IOException, PersonNotFoundException, AnimalNotFoundException, 
                   NotEnoughFoodException, UnauthorizedOperationException {
        
        Person person = persons.get(personId);
        if (person == null) {
            throw new PersonNotFoundException("There are no visitors or personnel with the id " + personId);
        }
        
        Animal animal = animals.get(animalName);
        if (animal == null) {
            throw new AnimalNotFoundException("There are no animals with the name " + animalName + ".");
        }
        
        person.feedAnimal(animal, meals, foodStock, outputFile);
    }
    
    /**
     * Appends a line of text to the output file
     * @param outputFile path to the output file
     * @param text text to append
     * @throws IOException if there's an error writing to file
     */
    private void appendToOutput(String outputFile, String text) throws IOException {
        try (FileWriter writer = new FileWriter(outputFile, true)) {
            writer.write(text + "\n");
        }
    }
}