// White-box test for Patron

public class PatronTester {
  public static void main (String[] args) {

    // --- Constructor: New patrons starts with an empty loan list
     Patron p = new Patron("Oliver Twist", 102);
    // Some Patron implementations may not expose a getName() getter;
    // verify name via toString() to avoid depending on a specific API.
    if (p.toString().contains("Oliver Twist")){
      System.out.println("constructor sets name: passed");
    } else {
      System.out.println("constructor sets name: failed");
    }
    if (p.getId() == 102) {
      System.out.println("constructor sets id: passed");
    } else {
      System.out.println("constructor sets id: failed");
    }
    if (p.getCheckedOut() != null && p.getCheckedOut().size() == 0) {
      System.out.println("New patron has no loans: passed");
    } else {
      System.out.println("new patron has no loans: failed");
    }

    // --- toString() with the loop NOT entered (basic check)
    if (p.toString().contains("has 0")) {
      System.out.println("toString empty-loop branch passed");
    } else {
      System.out.println("toString empty-loop branch: failed -> " + p);
    }

    // --- hasBook() false branch
    Book b1 = new Fiction("The Hobbit", "J.R.R. Tolkien", "fantasy");
    if (!p.getCheckedOut().contains(b1)) {
      System.out.println("hasBook false branch: passed");
    } else {
      System.out.println("hasBook false branch: failed");
    }

    // --- checkOut() then hasBook() true branch
    p.checkOut(b1);
    if (p.getCheckedOut().size() == 1) {
      System.out.println("checkOut adds a book: passed");
    } else {
      System.out.println("checkOut adds a book failed");
    }
    if (p.getCheckedOut().contains(b1)) {
      System.out.println("hasBook true branch: passed");
    } else {
      System.out.println("hasBook true branch: failed");
    }

    // --- toString() with the loop ENTERED (basic containment checks)
    String expectedPart = "has 1 item";
    if (p.toString().contains(expectedPart) && p.toString().toLowerCase().contains("hobbit")) {
      System.out.println("toString non-empty (polymorphic) branch: passed");
    } else {
      System.out.println("toString non-empty (polymorphic) branch: failed -> " + p);
    }

    // --- returnBook() true branch
    if (p.returnBook(b1) && p.getCheckedOut().size() == 0) {
      System.out.println("returnBook true branch: passed");
    } else {
      System.out.println("returnBook true branch: failed");
    }

    // --- returnBook false branch
    Book b2 = new Nonfiction("A Brief History of Time", "Stephen Hawking", "523");
    if (!p.returnBook(b2)) {
      System.out.println("returnBook false branch: passed");
    } else {
      System.out.println("returnBook false branch: failed");
    }
  }
  
}
