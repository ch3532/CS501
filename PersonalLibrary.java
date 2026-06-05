// imports

import java.util.ArrayList;
import java.util.Scanner;

// PersonalLibrary is the Driver
// Master catalog and the list of patrons
// Master catalog, an ArrayList of Book, holds both Fiction and Nonfiction objects

public class PersonalLibrary {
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
    return readValidatedInt(0, 7);
  }

  // --- Search Options ---

  public void searchByTitle () {
    System.out.print("Enter a title, or part of one, to search for: ");
    String q = input.nextLine().trim();
    boolean found = false;
    for (Book b : catalog) {
      if (b.getTitle().toLowerCase().contains(q.toLowerCase())) {
        System.out.println(" " + b); // polymorphic toString
        found = true;
      }
    }
    if (!found) {
        System.out.println("No titles match \"" + q + "\".");
    }
  }
    
  public void searchByAuthor () {
    System.out.print("Enter an author, or part of their name, to search for: ");
    String q = input.nextLine().trim();
    boolean found = false;
    for (Book b : catalog) {
      if (b.getCreator().toLowerCase().contains(q.toLowerCase())) {
        System.out.println(" " + b); // polymorphic toString
        found = true;
      }
    }
    if (!found) {
        System.out.println("No authors match \"" + q + "\".");
    }
  }

  public void searchByCategory() {
    System.out.print("Enter a category (Fiction or Nonfiction): ");
    String category = input.nextLine().trim();
    if (!category.equalsIgnoreCase("Fiction") && !category.equalsIgnoreCase("Nonfiction")) {
      System.out.println("\"" + category + "\" is not a valid category. Please type Fiction or Nonfiction.");
      return;
    }
    boolean found = false;
    for (Book b : catalog) {
      if (categoryMatches(b, category)) {
          System.out.println(" " + b);
          found = true;
      }
    }
    if (!found) {
        System.out.println("No " + category + " titles found.");
          }
  }
    
  // --- Circulation Options ---

  // Checkout Book
  public void checkOut() {
    System.out.print("Enter the exact title of the book to check out: ");
    String title = input.nextLine().trim();
    Book book = findBookByTitle(title);
    if (book == null) {
      System.out.println("Sorry, there is no book titled \"" + title + "\" in the catalog.");
      return;
    }
    if (!book.isAvailable()) {
      System.out.println("\"" + book.getTitle() + "\" is already checked out.");
      return;
    }
    Patron patron = promptAndFindOrCreatePatron();
    book.setAvailable(false);
    patron.checkOut(book);
    System.out.println("Checked out " + book + " to " + patron.getName() + ".");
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
    Book book = findBookByTitle(title);
    if (book == null || !patron.hasBook(book)) {
      System.out.println(patron.getName() + " does not currently have that book.");
      return;
    }
    patron.returnBook(book);
    book.setAvailable(true);
    System.out.println("Returned: " + book + ".");
  }

  // View Patron Loans
  public void viewPatronLoans() {
    System.out.print("Enter the patron's ID number: ");
    int id = readValidatedInt(0, Integer.MAX_VALUE);
    Patron patron = findPatronById(id);
    if (patron == null) {
      System.out.println("No patron found with ID " + id + ".");
      return;
    }
    System.out.println(patron); // calls polymorphic toString on each book
  }

  // Add Book to Catalog
  public void addBook() {
    System.out.println("Is this a (1) Fiction or (2) Nonfiction book?");
    System.out.print("Enter 1 or 2: ");
    int kind = readValidatedInt(1, 2);
    System.out.print("Enter the title: ");
    String title = input.nextLine().trim();
    System.out.print("Enter the author/creator: ");
    String creator = input.nextLine().trim();
    if (kind == 1) {
      System.out.print("Enter the genre (e.g., Fantasy, Mystery, Sci-Fi, Romance): ");
      String genre = input.nextLine().trim();
      addToCatalog(new Fiction(title, creator, genre));
    } else {
      System.out.print("Enter the Dewey Decimal Number ###: ");
      String dewey = input.nextLine().trim();
      addToCatalog(new Nonfiction(title, creator, dewey));
    }
    System.out.println("Added \"" + title + "\" to the catalog.");
  }

  // --- Helper Methods ---

  public int readValidatedInt (int min, int max) {
    while (true) {
      if (input.hasNextInt()) {
        int value = input.nextInt();
        input.nextLine(); // Consume rest of the line
        if (value >= min && value <= max) {
          return value;
        }
        System.out.println("Please enter a number between " + min + " and " + max + ".");
      } else {
        System.out.println("Please enter a number between " + min + " and " + max + ".");
        input.nextLine(); // discard invalid line
      }
    }
  }

  public boolean categoryMatches (Book b, String category) {
    if (category.equalsIgnoreCase("Fiction")) {
      return b instanceof Fiction;
    } else if (category.equalsIgnoreCase("Nonfiction")) {
      return b instanceof Nonfiction;
    }
    return false;
  }

  public Book findBookByTitle(String title) {
    for (Book b : catalog) {
      if (b.getTitle().equalsIgnoreCase(title)) {
        return b;
      }
    }
    return null;
  }

  public Patron findPatronById(int id) {
    for (Patron p : patrons) {
      if (p.getId() == id) {
        return p;
      }
    }
    return null;
  }

  private Patron promptAndFindOrCreatePatron() {
    System.out.print("Enter the patron's ID number: ");
    int id = readValidatedInt(0, Integer.MAX_VALUE);
    Patron patron = findPatronById(id);
    if (patron == null) {
      System.out.print("No patron with that ID yet. Enter a name to create one: ");
      String name = input.nextLine().trim();
      patron = new Patron(name, id);
      registerPatron(patron);
      System.out.println("Created new patron: " + name + " (id " + id + ").");
    }
    return patron;
  }

  public void addToCatalog(Book b) {
    catalog.add(b);
  }

  public void registerPatron(Patron p) {
    patrons.add(p);
  }

  public ArrayList<Book> getCatalog() {
    return catalog;
  }

  public ArrayList<Patron> getPatrons() {
    return patrons;
  }

  // Starting Catalog

  public void seedSampleData() {
    addToCatalog(new Fiction("The Hobbit", "J.R.R. Tolkien", "Fantasy"));
    addToCatalog(new Fiction("To Kill a Mockingbird", "F. Scott Fitzgerald", "Historical"));
    addToCatalog(new Nonfiction("Becoming", "Michelle Obama", "920"));
    addToCatalog(new Nonfiction("A Brief History of Time", "Stephen Hawking", "523"));
    registerPatron(new Patron("Jane Eyre", 101));
  }

}