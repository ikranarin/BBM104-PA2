import java.io.*;
import java.util.*;

/**
 * Main class that handles the zoo management system.
 * It reads from files and processes commands to simulate a zoo management system.
 */
public class Main {
    
    /**
     * Main method that processes command line arguments and runs the zoo management system
     * @param args command line arguments containing file paths
     */
    public static void main(String[] args) {
        if (args.length != 5) {
            System.out.println("Please provide all required file paths");
            return;
        }
        
        String animalsFile = args[0];
        String personsFile = args[1];
        String foodsFile = args[2];
        String commandsFile = args[3];
        String outputFile = args[4];
        
        try {
            // Clear or create output file
            FileWriter outputWriter = new FileWriter(outputFile);
            outputWriter.close();
            
            ZooManager zooManager = new ZooManager();
            
            // Initialize the system
            zooManager.initializeAnimals(animalsFile, outputFile);
            zooManager.initializePersons(personsFile, outputFile);
            zooManager.initializeFoods(foodsFile, outputFile);
            
            // Process commands
            zooManager.processCommands(commandsFile, outputFile);
            
        } catch (IOException e) {
            System.out.println("Error handling files: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("An error occurred: " + e.getMessage());
        }
    }
}