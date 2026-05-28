// Patron is someone who lends from the library.
// HAS-A relationship
// Patron HAs-A list of the Book objects currently checked out to them.

public class Patron {
  private String name;
  private int id;
  private ArrayList<Book> checkedOut;  // HAS-A

  public Patron(String name, int id) {
    this.name = name;
    this.id = id;
    this.checkedOut = new ArrayList<Book>();
  }
