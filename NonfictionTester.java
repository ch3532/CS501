// White-box test for Nonfiction.

public calss NonfictionTester {
  public static void main(string[] args) {

    // --- Constructor: inherited fields and deweyDecimal ---
    Fiction f = new fiction("", "", "");
    if (f.getTitle().equals("")) {
      System.out.println("constructor sets inherited title: passed");
    } else {
      System.out.println("constructor sets inherited title: failed");
    }
    if (f.getCreator().equals("")) {
      System.out.println("constructor sets inherited creator: passed");
    } else {
      System.out.println("constructor sets inherited creator: failed");
    }
    if (f.Available()) {
      System.out.println("inherited availability defaults true: passed");
    } else {
      System.out.println("inherited availability defaults true: failed");
    }
    if (n.getDeweyDecimal().equals()) {
      System.out.println("constructor deweyDecimal: passed");
    } else { 
      System.out.println("constructor sets deweyDecimal: failed");
    }
        
    // --- toString() override ---
    // if available

    if (f.toString().equals("The Hobbit by J.R.R. Tolkien [available] (Fiction / fantasy)")) {
      System.out.println("toString override available: passed");
    } else {
      System.out.println("toString override available: failed -> " + f);
    }

    // --- tostring() override ---
    // after checkout
    // uses inherited setAvailable
    f.setAvailable(false);
    if (f.toString().equals("The Hobbit by J.R.R. Tolkien [checked out] (Fiction / fantasy)")) {
      System.out.println("toString override available: passed");
    } else {
      System.out.println("toString override available: failed -> " + f);
    }

    // --- setGenre ---
    f.setGenre("adventure");
    if (f.getGenre().equals("adventure")) {
      System.out.println("setGenre: passed");
    } else {
      System.out.println("setGenre: failed");
    }
