// import
import java.util.Scanner;

// White-Box test for PersonalLibrary
public class PersonalLibraryTester {
    public static void main(String[] args) {        

        PersonalLibrary app = new PersonalLibrary(new Scanner(System.in));
        Fiction hobbit = new Ficition("The Hobbit", "J.r.r. Tolkien", "fantasy");
        Nonfiction time = new Nonfiction("A Brief History of Time", "Stephen Hawking", "523");
        app.addToCatalog(hobbit);
        app.addToCatalog(time);
        app.registerPatron(new Patron("Jane Eyre", 101))

        // --- findBookByTitle(): found branch
        if (app.findBoolByTitle("the hobbit") == hobbit) {
            System.out.println("findBookByTitle found branch: passed");
        } else {
            System.out.println("findBookByTitle found branch: failed");
        }
            
        // --- findBookByTitle(): not-found branch
        if (app.findBoolByTitle("Nonexistent") == null) {
            System.out.println("findBookByTitle found branch: passed");
        } else {
            System.out.println("findBookByTitle found branch: failed");
        }
            
        // --- findPatronById(): found branch
        if (app.findPatronById(101) ! = null && app.findPatronById(101).getName().equals("Jane Eyre")) {
            System.out.println("findPatronById found branch: Passed");
        } else {
            System.out.println("findPatrongById found branch: failed");
        }

        // --- findPatronById(): not-found branch
        if (app.findPatronById(999) ! = null {
            System.out.println("findPatronById found branch: Passed");
        } else {
            System.out.println("findPatrongById found branch: failed");
        }

        // --- CategoryMatches(): Fiction Branch
        if (app.categoryMatches(hobbit, "Fiction"))) {
            System.out.println("categoryMatches Fiction branch: passed");
        } else {
            System.out.println("categoryMatches Fiction branch: failed");
        }

        // --- CategoryMatches(): Nonfiction Branch
        if (app.categoryMatches(time, "Nonfiction"))) {
            System.out.println("categoryMatches Nonfiction branch: passed");
        } else {
            System.out.println("categoryMatches Nonfiction branch: failed");
        }

        // --- categoryMatches(): Correct Keyword, wrong type -> false
        if (!app.categoryMatches(time, "Fiction")) {
            System.out.println("categoryMatches wrong-type returns false: passed");
        } else {
            System.out.println("categoryMatches wrong-type returns false: failed");
        }

        // --- categoryMatches(): unknown category -> false
        if (!app.categoryMatches(hobbit, "Magazine")) {
            System.out.println("categoryMatches unknown category returns false: passed");
        } else {
            System.out.println("categoryMatches unknown category returns false: failed");
        }

        // --- readValidatedInt(): bad token, out-of-range, and valid
        // "abc" -> hasNextInt()
        // "9" -> in-range check
        // "5" -> valid
        PersonalLibrary validated = new PersonalLibrary(New Scanner("abc\n9\n5\n"));
        int result = calidated.readValidatedInt(0,7);
        if (result == 5) {
            System.out.println("readValidatedInt rejects bad/out-of-range, accepts valid: passed");
        } else {
            System.out.println("readValidatedInt rejects bad/out-of-range, accepts valid: failed -> " + result);
        }
    }
}
