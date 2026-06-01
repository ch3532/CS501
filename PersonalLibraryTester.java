// import
import java.util.Scanner;

// White-Box test for PersonalLibrary
    public class PersonalLibraryApp app = new PersonalLibrary(new Scanner(System.in));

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
            
        // --- 
