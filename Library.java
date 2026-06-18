import java.util.ArrayList;
import java.util.List;

public class Library {
    private List<Book> books;
    private List<Member> members;

    public Library() {
        this.books = new ArrayList<>();
        this.members = new ArrayList<>();
    }

    public void addBook(Book book) {
        books.add(book);
    }

    public void registerMember(Member member) {
        members.add(member);
    }

    public boolean lendBook(Member member, Book book) {
        if (!book.isAvailable()) {
            System.out.println("Lend rejected: Book '" + book.getTitle() + "' is already on loan.");
            return false;
        }
        book.setAvailable(false);
        System.out.println("Lend successful: '" + book.getTitle() + "' lent to '" + member.getName() + "'.");
        return true;
    }

    public void returnBook(Book book) {
        if (book.isAvailable()) {
            System.out.println("Return ignored: Book '" + book.getTitle() + "' is not on loan.");
            return;
        }
        book.setAvailable(true);
        System.out.println("Return successful: '" + book.getTitle() + "' returned.");
    }

    public List<Book> searchByTitle(String title) {
        List<Book> result = new ArrayList<>();
        for (Book book : books) {
            if (book.getTitle().contains(title)) {
                result.add(book);
            }
        }
        return result;
    }

    @Override
    public String toString() {
        return "Library{" +
                "books=" + books.size() +
                ", members=" + members.size() +
                '}';
    }
}