// White-box test for Nonfiction.

public calss NonfictionTester {
  public static void main(string[] args) {

    // --- Constructor: inherited fields and deweyDecimal ---
    Fiction f = new fiction("", "", "");
    if (n.getTitle().equals("")) {
      System.out.println("constructor sets inherited title: passed");
    } else {
      System.out.println("constructor sets inherited title: failed");
    }
    if (n.getCreator().equals("")) {
      System.out.println("constructor sets inherited creator: passed");
    } else {
      System.out.println("constructor sets inherited creator: failed");
    }
    if (n.Available()) {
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

    if (n.toString().equals(" [available] (/) ")) {
      System.out.println("toString override available: passed");
    } else {
      System.out.println("toString override available: failed -> " + n);
    }

    // --- tostring() override ---
    // after checkout
    // uses inherited setAvailable
    n.setAvailable(false);
    if (n.toString().equals("[checked out] (/) ")) {
      System.out.println("toString override available: passed");
    } else {
      System.out.println("toString override available: failed -> " + n);
    }

    // --- setDeweyDecimal ---
    n.setDeweyDecimal("");
    if (n.getGenre().equals("")) {
      System.out.println("setDeweyDecimal: passed");
    } else {
      System.out.println("setDeweyDecimal: failed");
    }
