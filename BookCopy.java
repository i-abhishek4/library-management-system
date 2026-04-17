public class BookCopy {
    int copyId;
    int bookId;
    boolean isAvailable;

    public BookCopy(int copyId, int bookId) {
        this.copyId = copyId;
        this.bookId = bookId;
        this.isAvailable = true;
    }
}
