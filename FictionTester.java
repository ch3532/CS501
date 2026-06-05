// White-box test for Fiction.

public class FictionTester {
  public static void main(String[] args) {

    // --- Constructor: inherited fields and Genre ---
    Fiction f = new Fiction("The Hobbit", "J.R.R. Tolkien", "fantasy");
    if (f.getTitle().equals("The Hobbit")) {
      System.out.println("constructor sets inherited title: passed");
    } else {
      System.out.println("constructor sets inherited title: failed");
    }
    if (f.getCreator().equals("J.R.R. Tolkien")) {
      System.out.println("constructor sets inherited creator: passed");
    } else {
      System.out.println("constructor sets inherited creator: failed");
    }
    if (f.isAvailable()) {
      System.out.println("inherited availability defaults true: passed");
    } else {
      System.out.println("inherited availability defaults true: failed");
    }
    if (f.getGenre().equals("fantasy")) {
      System.out.println("constructor sets genre: passed");
    } else { 
      System.out.println("constructor sets genre: failed");
    }
        
    // --- toString() override ---
    // if available

    if (f.toString().equals("The Hobbit by J.R.R. Tolkien [available] (Fiction / fantasy)")) {
      System.out.println("toString override available: passed");
    } else {
      System.out.println("toString override available: failed -> " + f);
    }

    // --- toString() override ---
    // after checkout
    // uses inherited setAvailable
    f.setAvailable(false);
    if (f.toString().equals("The Hobbit by J.R.R. Tolkien [checked out] (Fiction / fantasy)")) {
      System.out.println("toString override checked out: passed");
    } else {
      System.out.println("toString override checked out: failed -> " + f);
    }

    // --- setGenre ---
    f.setGenre("adventure");
    if (f.getGenre().equals("adventure")) {
      System.out.println("setGenre: passed");
    } else {
      System.out.println("setGenre: failed");
    }
  }

}