// Book is the superclass for everything that circulates in the library.
// Fiction and Nonfiction extend in an IS-A relationship.
// Title, creator, and available
// Available = True, Lent = False

public class Book {
  private String title;
  private String creator; // author
  private boolean available; // T or F

// New books are automatically available

  public Book(String title, String creator) {
    this.title = title;
    this.creator = creator;
    this.available = true;
  }
  
  public String getTitle() {
    return title;
  }
  
  public String getCreator() {
    return creator;
  }
  
  public boolean isAvailable() {
    return available;
  }
  
  public void setAvailable(boolean flag) {
    this.available = flag;
  }
  
  public void setTitle(String title) {
    this.title = title;
  }
  
  public void setCreator(String creator) {
    this.creator = creator;
  }
  
  // Subclass override
  
  public String toString() {
    String status;
    if (available) {
      status = "available";
    } else {
      status = "checked out";
    }
    return title + " by " + creator + "  [" + status + "]";
  }

}