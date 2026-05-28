// Book is the superclass for everything that circulates in the library.
// Fiction and Nonfiction extend in an IS-A relationship.
// Title, creator, and available
// Available = True, Lent = False

Public class Book {
  private String title;
  private String creator; // author
  private boolean available; // T or F

// New books are automatically available(T)

Public Book(String title, String creator) {
  this.title = title;
  this.creator = creator;
  this.available = true;
}

