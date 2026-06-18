import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class Loan {

    public static void main(String[] args) {
        // Example usage
        Member member = new Member("M001", "John Doe");
        Book book = new Book("B001", "Java Programming", "Author A");
        Loan loan = new Loan(member, book);

        System.out.println(loan);
    }

    private static class Member {
        private String id;
        private String name;

        public Member(String id, String name) {
            this.id = id;
            this.name = name;
        }

        public String getId() {
            return id;
        }

        public String getName() {
            return name;
        }
    }

    private static class Book {
        private String id;
        private String title;
        private String author;
        private static final DateTimeFormatter DATE_FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd");

        public Book(String id, String title, String author) {
            this.id = id;
            this.title = title;
            this.author = author;
        }

        public String getId() {
            return id;
        }

        public String getTitle() {
            return title;
        }

        public String getAuthor() {
            return author;
        }
    }

    private Member member;
    private Book book;
    private String borrowDate;
    private String dueDate;

    public Loan(Member member, Book book) {

        this.member = member;
        this.book = book;
        LocalDate today = LocalDate.now();
        this.borrowDate = today.format(Loan.Book.DATE_FORMATTER);
        this.dueDate = today.plusDays(14).format(Loan.Book.DATE_FORMATTER);
    }

    public Member getMember() {
        return member;
    }

    public Book getBook() {
        return book;
    }

    public String getBorrowDate() {
        return borrowDate;
    }

    public String getDueDate() {
        return dueDate;
    }

    @Override
    public String toString() {
        return "Loan [BookId=" + book.getId()
                + ", Book=" + book.getTitle()
                + ", Author=" + book.getAuthor()
                + ", MemberId=" + member.getId()
                + ", Member=" + member.getName()
                + ", BorrowDate=" + borrowDate
                + ", DueDate=" + dueDate + "]";
    }
}