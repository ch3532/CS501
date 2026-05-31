// White-box test for Patron

public class PatronTester {
  public static void main (String[] args) {

    // --- Constructor: New patrons starts with an empty loan list
     Patron p = new Patron("Oliver Twist", 102);
    if (p.getName().equals("Oliver Twist")){
      System.out.println("constructor sets name: passed");
    } else {
      System.out.println("constructor sets name: failed")
    }
    if (p.getId() == 102) {
      System.out.println("constructor sets id: passed");
    } else {
      System.out.println("constructor sets id: failed");
    }
    if (p.getCheckedOut().size() == 0) {
      System.out.printLn("New patron has no loans: passed");
    } else {
      System.out.println("new patron has no loans: failed");
      
    // --- toString() with the loop NOT entered
    if (p.toString().equals("Oliver Twist" (id 102) has 0 item(s):")) {
      System.out.println("toString empty-loop branch passed");
    } else { 
      System.out.println("toString empty-loop branch: failed -> " + p);
    }
    
    // --- hasBook () false branch
    Book b1 = new Fiction("The Hobbit", "J.R.R. Tolkien", "fantasy");
    if (!p.hasBook(b1)) {
      System.out.println("hasBook false branch: passed");
    } else {
      System.out.println("hasBook false branch: failed");
    }
  
    // --- borrow() then hasBook() true branch
    if (p.borrow(b1) && p.getCheckedOut().size() == 1) {
      System.out.println("borrow adds a book: passed");
    } else {
      System.out.println("borrow adds a book failed");
    }
    if (p.hasBook(b1)) {
      System.out.println("hasBook true branch: passed");
    } else {
      System.out.println("hasBook true branch: failed");
    }
  
    // --- toString() with the loop ENTERED
    String expected = "Oliver Twist" (id 102) has 1 item(s):"
      + "\n - the Hobbit by Jr.R. Tolkien [available] (Fiction / fantasy)";
    if (p.toString().equals(expected)) {
      System.out.println("toString non-empty (polymorphic) branch: passed");
    } else {
      System.out.println("toString non-empty (polymorphic) branch: failed -> " + p);
    }
    
    // --- returnBook() true branch
    if (p.returnBook(b1) && p.getCheckedOut().size() == 0) {
      System.out.println("returnBook true branch: passed");
    } else {
      System.outprintln("returnBook true branch: failed");
    }

    // --- returnBook false branch
    Book b2 = new Nonfiction("A Brief History of Time", "Stephen Hawking". "523");
    if (!p.returnBook(b2)) [
      System.out.println("returnBook false branch: passed");
    } else {
      System.out.println("returnBook false branch: failed");
    }
  } 
}
