package elevate.labs;


	import java.io.*;
	import java.util.ArrayList;
	import java.util.InputMismatchException;
	import java.util.List;
	import java.util.Scanner;

	public class NotesApp {

	    private static final String FILE_NAME = "notes.txt";
	    private static final List<String> notes = new ArrayList<>();
	    private static final Scanner scanner = new Scanner(System.in);

	    public static void main(String[] args) {
	        System.out.println("Welcome to the Java Notes Application!");
	        loadNotesFromFile(); // Load any existing notes at startup

	        boolean running = true;
	        while (running) {
	            displayMenu();
	            try {
	                int choice = scanner.nextInt();
	                scanner.nextLine(); // Consume the newline character

	                switch (choice) {
	                    case 1:
	                        addNote();
	                        break;
	                    case 2:
	                        viewNotes();
	                        break;
	                    case 3:
	                        saveNotesToFile();
	                        break;
	                    case 4:
	                        running = false;
	                        System.out.println("Exiting application. Goodbye!");
	                        break;
	                    default:
	                        System.out.println("Invalid choice. Please enter a number between 1 and 4.");
	                }
	            } catch (InputMismatchException e) {
	                System.out.println("Invalid input. Please enter a number.");
	                scanner.nextLine(); // Clear the invalid input from the scanner
	            }
	        }
	        scanner.close();
	    }

	    private static void displayMenu() {
	        System.out.println("\n--- Menu ---");
	        System.out.println("1. Add a new note");
	        System.out.println("2. View all notes");
	        System.out.println("3. Save notes to file");
	        System.out.println("4. Exit");
	        System.out.print("Enter your choice: ");
	    }

	    private static void addNote() {
	        System.out.print("Enter your note: ");
	        String note = scanner.nextLine();
	        notes.add(note);
	        System.out.println("Note added successfully!");
	    }

	    private static void viewNotes() {
	        if (notes.isEmpty()) {
	            System.out.println("There are no notes to display.");
	        } else {
	            System.out.println("\n--- Your Notes ---");
	            for (int i = 0; i < notes.size(); i++) {
	                System.out.println((i + 1) + ". " + notes.get(i));
	            }
	        }
	    }

	    private static void saveNotesToFile() {
	        // Use a try-with-resources block to automatically close the writer
	        try (PrintWriter writer = new PrintWriter(new FileWriter(FILE_NAME))) {
	            for (String note : notes) {
	                writer.println(note);
	            }
	            System.out.println("Notes successfully saved to " + FILE_NAME);
	        } catch (IOException e) {
	            System.out.println("An error occurred while saving notes: " + e.getMessage());
	        }
	    }

	    private static void loadNotesFromFile() {
	        File file = new File(FILE_NAME);
	        if (!file.exists()) {
	            System.out.println("No existing notes file found. Starting with an empty list.");
	            return;
	        }

	        // Use a try-with-resources block to automatically close the reader
	        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
	            String line;
	            while ((line = reader.readLine()) != null) {
	                notes.add(line);
	            }
	            System.out.println("Notes successfully loaded from " + FILE_NAME);
	        } catch (IOException e) {
	            System.out.println("An error occurred while loading notes: " + e.getMessage());
	        }
	    }
	}


