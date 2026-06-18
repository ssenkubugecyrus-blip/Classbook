public class Book {
   
   public static void main(String[] args) {
      // Example usage
      Book book1 = new Book("B001", "Java Programming");
      Book book2 = new Book("B002", "Python Programming", "Author B");

      System.out.println(book1);
      System.out.println(book2);
   }

   private String isbn;
   private String title;
   private String author;
   private boolean available;

   // constructor 1
   public Book(String isbn, String title) {
      this.isbn = isbn;
      this.title = title;
      this.author = "Unknown";
      this.available = true;
   }

   // constructor 2 (overloaded)
   public Book(String isbn, String title, String author) {
      this.isbn = isbn;
      this.title = title;
      this.author = author;
      this.available = true;
   }

   // getters and setters
   public String getIsbn() {
      return isbn;
   }

   public void setIsbn(String isbn) {
      this.isbn = isbn;
   }

   public String getTitle() {
      return title;
   }

   public void setTitle(String title) {
      this.title = title;
   }

   public String getAuthor() {
      return author;
   }

   public void setAuthor(String author) {
      this.author = author;
   }

   public boolean isAvailable() {
      return available;
   }

   public void setAvailable(boolean available) {
      this.available = available;
   }

   @Override
   public String toString() {
      return "Book {" +
            "isbn='" + isbn + '\'' +
            ", title='" + title + '\'' +
            ", author='" + author + '\'' +
            ", available=" + available +
            '}';
   }
}
