// imports

import java.util.ArrayList;
import java.util.Scanner;

// PersonalLibrary is the Driver
// Master catalog and the list of patrons
// Master catalog, an ArrayList of Book, holds both Fiction and Nonfiction objects

public class Personal LibraryApp {
  private ArrayList<Book> catalog;
  private ArrayList<Patron> patrons;
  private Scanner input;

  // Normal Constructor
  public PersonalLibrary() {
    this(new Scanner(System.in));
  }

  // Constructor accepts a Scanner
  public PersonalLibrary(Scanner input) {
    
