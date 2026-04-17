import java.time.LocalDate;

public class Transaction {
    int copyId;
    int userId;
    LocalDate issueDate;
    LocalDate returnDate;

    public Transaction(int copyId, int userId) {
        this.copyId = copyId;
        this.userId = userId;
        this.issueDate = LocalDate.now();
    }
}
