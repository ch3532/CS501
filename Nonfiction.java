// Nonfiction IS-A Book
// Dewer Decimal classification and overrides toString() to show classification detail.

public class Nonfiction extends Book {
  private String deweyDecimal;

  public Nonfiction(String title, String creator, String deweyDecimal) {
    super(title, creator);
    this.deweyDecimal = deweyDecimal;
  }

  public String getDeweyDecimal() {
    return deweyDecimal;
  }

  public void setDeweyDecimal(String d) {
    this.deweyDecimal = d;
  }

  // Subclass override
  public String toString() {
    return super.toString() + " (Nonfiction / Dewey " + deweyDecimal + ")";
  }

}