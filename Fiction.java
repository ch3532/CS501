// Fiction IS-A Book
// Genre field and overrides toString() to show category and genre.

public class Fiction extends Book {
  private String genre;

  public Fiction(String title, String creator, String genre) {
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
