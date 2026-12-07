
class Book {

    private int bookId;
    private String bookName;
    private boolean available;

    Book(int bookId, String bookName) {
        this.bookId = bookId;
        this.bookName = bookName;
        this.available = true;
    }

    int getBookId() {
        return bookId;
    }

    String getBookName() {
        return bookName;
    }

    boolean isAvailable() {
        return available;
    }

    void setAvailable(boolean available) {
        this.available = available;
    }
}

class Member {
    int memberId;
    String memberName;

    Member(int memberId, String memberName) {
        this.memberId = memberId;
        this.memberName = memberName;
    }

    // ADD THIS - This is the fix
    int getMemberId() {
        return memberId;
    }

    String getMemberName() {
        return memberName;
    }
}

class Library {

    void borrowBook(Book book, Member member) {

        if (book.isAvailable()) {
            book.setAvailable(false);
            System.out.println(member.getMemberName()
                + " borrowed " + book.getBookName());
        } else {
            System.out.println("Book is already issued");
        }
    }

    void returnBook(Book book, Member member) {

        if (!book.isAvailable()) {
            book.setAvailable(true);
            System.out.println(member.getMemberName()
                + " returned " + book.getBookName());
        } else {
            System.out.println("Book was not issued");
        }
    }

    void displayBook(Book book) {
        System.out.println("Book ID: " + book.getBookId());
        System.out.println("Book Name: " + book.getBookName());
        System.out.println("Available: " + book.isAvailable());
    }

    public static void main(String[] args) {

        Library library = new Library();

        Book b1 = new Book(1, "Java Programming");
        Book b2 = new Book(2, "Python Programming");

        Member m1 = new Member(101, "Shalini");

        library.borrowBook(b1, m1);
        library.borrowBook(b1, m1);

        library.returnBook(b1, m1);

        library.displayBook(b1);
        library.displayBook(b2);
    }
}