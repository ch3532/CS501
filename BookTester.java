// White-box test for Book.

public class BookTester {
  public static void main(String[] args) {

    // --- Constructor: New book available by default

    Book b = new Book("Dune", "Frank Herbert");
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
      System.out.println("constructor sets title (duplicate check): passed");
    } else {
      System.out.println("constructor sets title: failed");
    }
    if (b.isAvailable()) {
      System.out.println("new book starts available: passed");
    } else {
      System.out.println("new book starts available: failed");
    }

    // --- toString(): "available" branch
    if (b.toString().equals("Dune by Frank Herbert [available]")) {
      System.out.println("toString available branch: passed");
    } else {
      System.out.println("toString available branch: failed -> " + b);
    }

    // --- setAvailable(false) + toString() "checked out" branch
    b.setAvailable(false);
    if (!b.isAvailable()) {
      System.out.println("setAvailable(false): passed");
    } else {
      System.out.println("setAvailable(false): failed");
    }
    if (b.toString().equals("Dune by Frank Herbert [checked out]")) {
      System.out.println("toString checked-out branch: passed");
    } else {
      System.out.println("toString checked-out branch: failed " + b);
    }

    // --- setAvailable(true)
    b.setAvailable(true);
    if (b.isAvailable()) {
      System.out.println("setAvailable(true): passed");
    } else {
      System.out.println("setAvailable(true): failed");
    }

    // --- setTitle / setCreator
    b.setTitle("Dune Messiah");
    if (b.getTitle().equals("Dune Messiah")) {
      System.out.println("setTitle: passed");
    } else {
      System.out.println("setTitle: failed");
    }
    b.setCreator("F. Herbert");
    if (b.getCreator().equals("F. Herbert")) {
      System.out.println("setCreator: passed");
    } else {
      System.out.println("setCreator: failed");
    }
  }

}