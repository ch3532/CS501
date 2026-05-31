// White-box test for Patron

public class PatronTester {
  public static void main (String[] args) {

  // --- Constructor: New patrons starts with an empty loan list
   Patron p = new Patron("Jane Eyre", 101);
  if (p.getName().equals("Jane Eyre")){
    System.out.println("constructor sets name: passed");
  } else {
    System.out.println("constructor sets name: failed")

      
  // --- toString() with the loop NOT entered

  // --- hasBook () false branch

  // --- borrow() then hasBook() true branch

  // --- toString() with the loop ENTERED

  // --- returnBook() true branch

  // --- returnBook false branch
