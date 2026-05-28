// Nonfiction IS-A Book
// Dewer Decimal classification and overrides toString() to show classification detail.

public class Nonfiction extends Book {
  private String deweyDecimal;

  public Nonfiction(String title, String creator, String genre) {
    super(title, creator);
    this.genre = genre;
  }

  public String getGenre() {
    return genre;
  }

  public void setGenre(String g) {
    this.genre = g;
  }

  // Subclass override
  public String toString() {
    return super.toString() + " (Fiction / " + genre + ")";
  }
}
