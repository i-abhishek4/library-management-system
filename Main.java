import java.util.Scanner;

public class Main{
    public static void main(String[] args) {
        Library library=new Library();
        Scanner sc=new Scanner(System.in);

        while(true){
            System.out.println("\n1.Add Book");
            System.out.println("2.Register User");
            System.out.println("3. Issue Book");
            System.out.println("4. Return Book");
            System.out.println("5. Search Book");
            System.out.println("6. View User Books");
            System.out.println("7. Show Available Books");
            System.out.println("8. Update Book");
            System.out.println("9. Remove Book");
            System.out.println("10. Exit");

            int choice=sc.nextInt();

            if(choice==1) {
                System.out.print("Enter book id:");
                int id=sc.nextInt();
                sc.nextLine();
                System.out.print("Enter title:");
                String title=sc.nextLine();
                System.out.print("Enter author: ");
                String author=sc.nextLine();

                boolean added = library.addBook(new Book(id, title, author));

                if (added) {
                    System.out.print("Enter number of copies: ");
                    int copies = sc.nextInt();

                    for (int i = 1; i <= copies; i++) {
                        library.addBookCopy(id * 100 + i, id);
                    }
                }
            } 
            else if (choice == 2) {
                System.out.print("Enter user id: ");
                int userId = sc.nextInt();
                sc.nextLine();
            
                System.out.print("Enter user name: ");
                String name = sc.nextLine();
            
                boolean registered = library.registerUser(new User(userId, name));
                if(registered)
                    System.out.println("User registered successfully.");
            }
            else if (choice == 3) {
                System.out.print("Enter book id: ");
                int bookId = sc.nextInt();
                System.out.print("Enter user id: ");
                int userId = sc.nextInt();
                library.issueBook(bookId, userId);
            }
            
            else if (choice == 4) {
                System.out.print("Enter copy id: ");
                int copyId = sc.nextInt();

                System.out.print("Enter user id: ");
                int userId = sc.nextInt();

                library.returnBook(copyId, userId);
            }
            
            else if (choice == 5) {
                sc.nextLine();
                System.out.print("Enter keyword: ");
                String keyword = sc.nextLine();
                library.searchBook(keyword);
            }
            
            else if (choice == 6) {
                System.out.print("Enter user id: ");
                int userId = sc.nextInt();
                library.viewUserBooks(userId);
            }
            
            else if (choice == 7) {
                library.showAvailableBooks();
            }
            
            else if (choice == 8) {
                System.out.print("Enter book id: ");
                int bookId = sc.nextInt();
                sc.nextLine();
            
                System.out.print("Enter new title: ");
                String title = sc.nextLine();
            
                System.out.print("Enter new author: ");
                String author = sc.nextLine();
            
                library.updateBook(bookId, title, author);
            }
            
            else if (choice == 9) {
                System.out.print("Enter book id: ");
                int bookId = sc.nextInt();
            
                library.removeBook(bookId);
            }
            
            else if (choice == 10) {
                break;
            }
        }
    }
}