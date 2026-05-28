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
    System.out.println(" 1. Search the catalog by title");
    System.out.println(" 2. Search the catalog by author");
    System.out.println(" 3. Search the catalog by category (Fiction/Nonfiction)");
    System.out.println(" 4. Check a book out to a patron");
    System.out.println(" 5. Return a book");
    System.out.println(" 6. View a patron's current loans");
    System.out.println(" 7. Add a new book to the catalog");
    System.out.println(" 0. Quit");
    System.out.println("Enter your choice (0-7): ");
    return readValidationInt(0, 7);
  }

  // --- Search Options ---

  public void searchByTitle () {

  }
    
  public void searchByAuthor ()

  }

  public void searchByCategory() {

  }
    
  // --- Circulation Options ---

  // Checkout Book
  public void checkOut() {
    System.out.print("Enter the exact title of the book to check out: ");
    String title = input.nextLine().trim();
    Book book = findBookByTitle(title);
    if (book == null) {
      System.out.println("Sorry, there in no book titled \"" + title + "\" in the catalog.");
      return;
    }
    if (!book.isAvailable()) {
      system.out.println("\"" + book.getTitle() + "\"is already checked out.");
      return;
    }
    Patron patron = promptAndFindOrCreatePatron();
    Book.setAvailable(false);
    patron.borrow(book);
    System.out.println("Checked out " + book + " to" + patron.getName() + ".");
  }

  // Return Book
  public void returnItem() {
    System.out.print("Enter the patron's ID number: ");
    int id = readValidatedInt(0, Integer.MAX_VALUE);
    Patron patron = findPatronById(id);
    if (patron == null) {
      System.out.println("No patron found with ID " + id + ".");
      return;
    }
    System.out.print("Enter the exact title of the book to return: ");
    String title = input.nextLine().trim();
    Book book = findBookTitle(title);
    if (book == null || !patron.hasbook(book)) {
      System.out.println(patron.getName() + " does not currently have that book.");
      return;
    }
    patron.returnBook(book);
    book.setavailable(true);
    System.outprintln("Returned: " + book + ".");
  }

  // View Patron Loans
  public void viewPatronLoans() {

  }

  // Add Book to Catalog
  public void addBook() {

  }

  // --- Helper Methods ---

  public int readValidatedInt (int min, int max) {

  }

  public boolean categoryMatches (Book b, String category) {

  }

  public Book findBookByTitle(String title) {

  }

  public Patron findPatronById(int id) {

  }

  private Patron promptAndFindOrCreatePatron() {

  }

  public void addToCatalog(Book b) {
    catalog.add(b);
  }

  public void registerPatron(Patron p) {
    patronsadd(p);
  }

  public ArrayList<Book> getCatalog() {
    return catalog;
  }

  public ArrayList<Patron> getPatrons() {
    return patrons;
  }

  // Starting Catalog

  public void seedSampleData() {
    addToCatalog(new Fiction("", "", ""));
    addToCalalog(new Nonfiction("", "", ""));
    registerPatron(new Patron("", ###));
  }
}
