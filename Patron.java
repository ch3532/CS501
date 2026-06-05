// Patron is someone who lends from the library.
// HAS-A relationship
// Patron HAs-A list of the Book objects currently checked out to them.

import java.util.ArrayList;

public class Patron {
  private String name;
  private int id;
  private ArrayList<Book> checkedOut;  // HAS-A

  public Patron(String name, int id) {
    this.name = name;
    this.id = id;
    this.checkedOut = new ArrayList<Book>();
  }

  public String getName() {
    return name;
  }

  public int getId() {
    return id;
  }

  public ArrayList<Book> getCheckedOut() {
    return checkedOut;
  }

  public boolean hasBook(Book book) {
    return checkedOut.contains(book);
  }

  public void checkOut(Book book) {
    if (book != null) {
      checkedOut.add(book);
    }
  }

  public boolean returnBook(Book book) {
    return checkedOut.remove(book);
  }

  public String toString() {
    String result = name + " (id " + id + ") has " + checkedOut.size() + " item(s) checked out:";
    for (Book b : checkedOut) {
      result += "\n  " + b;
    }
    return result;
  }

}
