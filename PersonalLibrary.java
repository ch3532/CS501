// imports

import java.util.ArrayList;
import java.util.Scanner;

// PersonalLibrary is the Driver
// Master catalog and the list of patrons
// Master catalog, an ArrayList of Book, holds both Fiction and Nonfiction objects

public class Personal LibraryApp {
  private ArrayList<Book> catalog;
  private ArrayList<Patron> patrons;
  private Scanner input;

  // Normal Constructor
  public PersonalLibrary() {
    this(new Scanner(System.in));
  }

  // Constructor accepts a Scanner
  public PersonalLibrary(Scanner input) {
    this.catalog = new ArrayList<Book>();
    this.patrons = new ArrayList<Patron>();
    this.input = input;
  }

  public static void main(String[] args) {
    PersonalLibrary app = new PersonalLibrary();
    app.seedSampleData();
    System.out.println("=== Personal Library Lending Tracker ===");

    int choice;
    do {
        choice = app.showMenu();
        switch (choice) {
          case 1:
          case 2:
          case 3:
          case 4:
          case 5:
          case 6:
          case 7:
          case 0:
        }
    } while (choice != 0);

    System.out.println(" ~ Goodbye ~");
  }

  // Menu Print
  public int showMenu() {
    System.out.println();
    System.out.println("Please choose an option:");
    System.out.println(" 1. ");
    System.out.println(" 2. ");
    System.out.println(" 3. ");
    System.out.println(" 4. ");
    System.out.println(" 5. ");
    System.out.println(" 6. ");
    System.out.println(" 7. ");
    System.out.println(" 0. ");
    System.out.println("Enter your choice (0-7): ");
    return readValidationInt(0, 7);
  }
