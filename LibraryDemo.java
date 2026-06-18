public class LibraryDemo {

    public static void main(String[] args) {
        Library library = new Library();

        System.out.println("Hello, LibraryDemo");

        // ---- Books (exercising both overloaded constructors)
        Book book1 = new Book("001", "Effective Java", "Joshua Bloch");
        Book book2 = new Book("002", "Head First Design Patterns"); // author defaults to "Unknown"
        Book book3 = new Book("003", "Clean Code", "Robert C. Martin");

        library.addBook(book1);
        library.addBook(book2);
        library.addBook(book3);

        // ---- Members ----
        Member alice = new Member("M001", "Alice Namugga");
        Member bob = new Member("M002", "Bob Okello");

        library.registerMember(alice);
        library.registerMember(bob);

        System.out.println("=== BEFORE ANY LOANS ===");
        printState(library);

        System.out.println();
        System.out.println("=== LENDING ===");
        library.lendBook(alice, book1); // accepted
        library.lendBook(bob, book2); // accepted
        library.lendBook(bob, book1); // REJECTED - book1 already on loan

        System.out.println();
        System.out.println("=== AFTER LENDING ===");
        printState(library);

        System.out.println();
        System.out.println("=== RETURN + RE-LEND ===");
        library.returnBook(book1);
        library.lendBook(bob, book1); // now succeeds

        System.out.println();
        System.out.println("=== AFTER RETURN + RE-LEND ===");
        printState(library);

        System.out.println();
        System.out.println("=== SEARCH: titles containing \"clean\" ===");
        for (Book found : library.searchByTitle("clean")) {
            System.out.println("  " + found);
        }

        System.out.println("Today's date: " + java.time.LocalDate.now());
    }

    private static void printState(Library library) {
        System.out.println(library);
    }
}
