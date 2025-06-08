package sprint;

import java.io.*;
import java.util.*;

/**
 * NotesCLI provides a command-line interface for managing notes within a collection.
 * It supports creating/loading collections from files, displaying, adding, and deleting notes.
 */
public class NotesCLI {

    private List<String> notes = new ArrayList<>();
    private String collectionName;
    private String filename;

    /**
     * Entry point: parses arguments and starts the CLI.
     */
    public static void main(String[] args) {
        // Handle arguments and help
        if (args.length != 1 || args[0].equals("-h") || args[0].equals("--help")) {
            printUsage();
            return;
        }

        String collectionName = args[0];

        // Instantiate and start the CLI
        NotesCLI cli = new NotesCLI(collectionName);
        cli.start();
    }

    /**
     * Constructor: initializes collection name and loads notes from file.
     */
    public NotesCLI(String collectionName) {
        this.collectionName = collectionName;
        this.filename = collectionName + ".txt";
        loadNotes();
    }

    /**
     * Loads notes from the collection file if it exists.
     */
    private void loadNotes() {
        File file = new File(filename);
        if (file.exists()) {
            try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
                String line;
                while ((line = reader.readLine()) != null) {
                    notes.add(line);
                }
            } catch (IOException e) {
                System.out.println("Error loading collection: " + e.getMessage());
            }
        }
        // If file doesn't exist, start with empty notes list
    }

    /**
     * Saves current notes to the collection file.
     */
    private void saveNotes() {
        File file = new File(filename);
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(file))) {
            for (String note : notes) {
                writer.write(note);
                writer.newLine();
            }
        } catch (IOException e) {
            System.out.println("Error saving collection: " + e.getMessage());
        }
    }

    /**
     * Prints usage instructions.
     */
    private static void printUsage() {
        System.out.println("Usage: java NotesCLI [COLLECTION]");
        System.out.println("\nThis tool allows users to manage short single-line notes within a collection.\n");
        System.out.println("Options:");
        System.out.println("  -h, --help       Show this help message and exit");
        System.out.println("  [COLLECTION]   The name of the collection to manage");
        System.out.println("\nExample:");
        System.out.println("  java NotesCLI packing_list");
    }

    /**
     * Starts the interactive CLI loop.
     */
    public void start() {
        Scanner scanner = new Scanner(System.in);
        // Display the Notes Tool Logo
        System.out.println("***************************************************");
        System.out.println(" _   _       _              _____           _         _ \n" + //
                        "| \\ | | ___ | |_ ___  ___  |_   _|__   ___ | | __   _/ |\n" + //
                        "|  \\| |/ _ \\| __/ _ \\/ __|   | |/ _ \\ / _ \\| | \\ \\ / / |\n" + //
                        "| |\\  | (_) | ||  __/\\__ \\   | | (_) | (_) | |  \\ V /| |\n" + //
                        "|_| \\_|\\___/ \\__\\___||___/   |_|\\___/ \\___/|_|   \\_/ |_|");
        System.out.println("***************************************************");
        System.out.println("Welcome to the notes tool!\n");
        System.out.println("Collection: " + collectionName + "\n");

        while (true) {
            showMenu();
            String choice = scanner.nextLine().trim();

            if (!choice.matches("[1-4]")) {
                System.out.println("Invalid operation. Please select 1, 2, 3, or 4.\n");
                continue;
            }

            switch (choice) {
                case "1":
                    showNotes();
                    break;
                case "2":
                    addNote(scanner);
                    break;
                case "3":
                    deleteNote(scanner);
                    break;
                case "4":
                    System.out.println("Bye bye!");
                    saveNotes();
                    return;
            }
        }
    }

    /**
     * Displays the menu options.
     */
    private void showMenu() {
        System.out.println("Select operation:\n");
        System.out.println("1. Show notes");
        System.out.println("2. Add a note");
        System.out.println("3. Delete a note");
        System.out.println("4. Exit");
        System.out.print("$> ");
    }

    /**
     * Displays all notes with numbering.
     */
    private void showNotes() {
        if (notes.isEmpty()) {
            System.out.println("\nNo notes found.\n");
            return;
        }
        System.out.println("\nNotes:");
        int index = 1;
        for (String note : notes) {
            // Creating 2 digit count for notes
            System.out.printf("%02d - %s%n", index++, note);
        }
        System.out.println();
    }

    /**
     * Adds a new note after validation.
     */
    private void addNote(Scanner scanner) {
        System.out.println("Enter the note:");
        System.out.print("$> ");
        String note = scanner.nextLine().trim();
        if (note.isEmpty()) {
            System.out.println("Note cannot be empty. Please enter a valid note.\n");
            return;
        }
        notes.add(note);
        saveNotes();
        System.out.println("\"" + note + "\" added to " + collectionName + "\n");
    }

    /**
     * Deletes a note based on user input.
     */
    private void deleteNote(Scanner scanner) {
        if (notes.isEmpty()) {
            System.out.println("No notes to delete.\n");
            return;
        }

        // Show current notes
        showNotes();

        System.out.println("Enter the number of the note to remove or 0 to cancel:");
        System.out.print("$> ");
        String input = scanner.nextLine().trim();

        if (!input.matches("\\d+")) {
            System.out.println("Invalid input. Please enter a valid note number or 0 to cancel.\n");
            return;
        }

        int noteNum = Integer.parseInt(input);
        if (noteNum == 0) {
            System.out.println("Delete cancelled.\n");
            return;
        }
        if (noteNum < 1 || noteNum > notes.size()) {
            System.out.println("Note number out of range. Please try again.\n");
            return;
        }

        String removedNote = notes.remove(noteNum - 1);
        saveNotes();
        System.out.println("\"" + removedNote + "\" deleted from " + collectionName + "\n");
    }
}