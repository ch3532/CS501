// White-box test for Fiction.

public calss FictionTester {
  public static void main(string[] args) {

    // --- Constructor: inherited fields and Genre ---
    Fiction f = new fiction("The Hobbit", "J.R.R. Tolkien", "fantasy");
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
    if (f.Available()) {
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

  
