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

  // --- borrow() then hasBook() true branch

  // --- toString() with the loop ENTERED

  // --- returnBook() true branch

  // --- returnBook false branch
