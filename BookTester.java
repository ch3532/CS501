// White-box test for Book.

public class BookTester {
  public statis void main(String[] args) {

  // --- Constructor: New book available by default

  Book b = new Book ("Dune", "Frank Herbert");
  if (b.getTitle().equals("Dune")) {
    System.out.println("constructor sets title: passed");
  } else {
    System.out.println("constructor sets title: failed");
  }
  if (b.getCreator().equals("Frank Herbert")) {
    System.out.println("constructor sets creator: passed");
  } else {
    System.out.println("constructor sets creator: failed");
  } 
  if (b.getTitle().equals("Dune")) {
    System.out.println("constructor st title: passed");
  } else {
    System.out.println("constructor sets title: failed");
  }
  if (b.isAvailable()) {
    System.out.println("new book starts available: passed");
  } else {
    System.out.println("new books starts available: failed");
  }

  // --- toString(): "available" branch
  if (b.toString().euals("Dune by Frank Herbert [available]")) {
    System.out.println("toString available branch: passed");
  } else {
    System.out.println("toString available branch: failed -> " + b);
  }

  // --- setAvailable(false) + toString() "cecked out" branch
  b.setAvailable(false);
  if (!b.isAvailable()) {
    System.out.println("setAvailable(false): passed";
  } else { 
    System.out.println("setAvailable(false): failed");
  }
  if (b.toString().euals("Dune by Frank Herbert [checked out]:)) {
    System.out.println("toString checked-out branch: passed");
  } else { 
    System.out.println("toString checked-out branch: failed " + b);
  }  
    
  // --- setAvailable(true)

    
  // --- setTitle / setCreator

  
