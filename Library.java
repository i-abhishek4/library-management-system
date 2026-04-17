import java.time.LocalDate;
import java.util.*;

public class Library {
    List<User> users = new ArrayList<>();
    List<Book> books = new ArrayList<>();
    List<BookCopy> bookCopies = new ArrayList<>();
    List<Transaction> transactions = new ArrayList<>();

    public boolean addBook(Book book) {

        for (Book b : books) {
            if (b.id == book.id) {
                System.out.println("Book ID already exists.");
                return false;
            }
        }
    
        books.add(book);
        System.out.println("Book added successfully.");
        return true;
    }

    public boolean registerUser(User user) {

        for (User u : users) {
            if (u.id == user.id) {
                System.out.println("User ID already exists.");
                return false;
            }
        }
    
        users.add(user);
        System.out.println("User registered successfully.");
        return true;
    }
    public void issueBook(int bookId, int userId) {

        boolean userExists = false;
        for (User u : users) {
            if (u.id == userId) {
                userExists = true;
                break;
            }
        }

        if (!userExists) {
            System.out.println("User not found.");
            return;
        }
        // prevent same user taking same book twice
        for (Transaction t : transactions) {
            if (t.userId == userId && t.returnDate == null) {
                for (BookCopy bc : bookCopies) {
                    if (bc.copyId == t.copyId && bc.bookId == bookId) {
                        System.out.println("User already has this book.");
                        return;
                    }
                }
            }
        }
    
        // find available copy
        for (BookCopy bc : bookCopies) {
            if (bc.bookId == bookId && bc.isAvailable) {
                bc.isAvailable = false;
                transactions.add(new Transaction(bc.copyId, userId));
                System.out.println("Book issued (Copy ID: " + bc.copyId + ")");
                return;
            }
        }
    
        System.out.println("No copies available.");
    }
    public BookCopy getBookCopyById(int copyId) {
        for (BookCopy bc : bookCopies) {
            if (bc.copyId == copyId) {
                return bc;
            }
        }
        return null;
    }
    public void returnBook(int copyId, int userId) {

        for (Transaction t : transactions) {
            if (t.copyId == copyId && t.userId == userId && t.returnDate == null) {

                t.returnDate = LocalDate.now();

                for (BookCopy bc : bookCopies) {
                    if (bc.copyId == copyId) {
                        bc.isAvailable = true;
                        break;
                    }
                }
                t.issueDate = LocalDate.now().minusDays(10); // Simulate late return for testing
                long days = java.time.temporal.ChronoUnit.DAYS
              .between(t.issueDate, t.returnDate);

                if (days > 7) {
                    long fine = (days - 7) * 10;
                    System.out.println("Late return! Fine: ₹" + fine);
                }else{
                    System.out.println("Book returned on time. No fine.");
                }
                return;
            }
        }

        System.out.println("Transaction not found.");
    }
    public void viewUserBooks(int userId) {
        boolean found = false;
    
        for (Transaction t : transactions) {
            if (t.userId == userId && t.returnDate == null) {
    
                BookCopy bc = getBookCopyById(t.copyId);
    
                if (bc != null) {
                    for (Book b : books) {
                        if (b.id == bc.bookId) {
                            System.out.println("Copy ID: " + bc.copyId +
                                               ", Title: " + b.title +
                                               ", Author: " + b.author);
                            found = true;
                        }
                    }
                }
            }
        }
    
        if (!found) {
            System.out.println("No books currently borrowed.");
        }
    }
    public void searchBook(String keyword) {
        boolean found = false;
        for (Book b:books) {
            if (b.title.toLowerCase().contains(keyword.toLowerCase()) ||
                b.author.toLowerCase().contains(keyword.toLowerCase())) {
    
                    System.out.println("ID: " + b.id +
                    ", Title: " + b.title +
                    ", Author: " + b.author);
                    found = true;
            }
        }
        if (!found) {
            System.out.println("No results found.");
        }
    }
    public void addBookCopy(int copyId, int bookId) {
        bookCopies.add(new BookCopy(copyId, bookId));
    }
    public void showAvailableBooks() {
        if (books.isEmpty()) {
            System.out.println("No books in library.");
            return;
        }

        for (Book b : books) {
            int totalCopies = 0;
            int availableCopies = 0;
    
            for (BookCopy bc : bookCopies) {
                if (bc.bookId == b.id) {
                    totalCopies++;
    
                    if (bc.isAvailable) {
                        availableCopies++;
                    }
                }
            }
    
            System.out.println("Book: " + b.title +
                               ", Author: " + b.author +
                               ", Total Copies: " + totalCopies +
                               ", Available: " + availableCopies);
        }
    }
    public void removeBook(int bookId) {

        // check if book exists
        boolean exists = false;
        for (Book b : books) {
            if (b.id == bookId) {
                exists = true;
                break;
            }
        }
    
        if (!exists) {
            System.out.println("Book not found.");
            return;
        }
    
        // check if any copy is currently issued
        for (Transaction t : transactions) {
            BookCopy bc = getBookCopyById(t.copyId);
            if (bc != null && bc.bookId == bookId && t.returnDate == null) {
                System.out.println("Cannot remove book. Some copies are currently issued.");
                return;
            }
        }
    
        // remove book
        books.removeIf(b -> b.id == bookId);
    
        // remove all copies
        bookCopies.removeIf(bc -> bc.bookId == bookId);
    
        System.out.println("Book and its copies removed successfully.");
    }
    public void updateBook(int bookId, String newTitle, String newAuthor) {

        for (Book b : books) {
            if (b.id == bookId) {
                b.title = newTitle;
                b.author = newAuthor;
                System.out.println("Book updated successfully.");
                return;
            }
        }
    
        System.out.println("Book not found.");
    }
}
