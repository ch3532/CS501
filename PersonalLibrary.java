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
          case 1: app.searchByTitle();     break;
          case 2: app.searchByAuthor();    break;
          case 3: app.searchByCategory();  break;
          case 4: app.checkOut();          break;
          case 5: app.returnItem();        break;
          case 6: app.viewPatronLoans();   break;
          case 7: app.addBook();           break;
          case 0: break;  // quit handled by loop condition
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
