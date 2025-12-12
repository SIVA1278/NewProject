
import java.util.ArrayList;
import java.util.Scanner;

class Books {
    int bookID;
    String title;
    String author;

    public Books(int bookID, String title, String author ){

        this.bookID=bookID;
        this.title=title;
        this.author=author;
    }

public String toString(){

        return "bookID: " + bookID + ", title: " + title + ", author: " + author;

    }

}

    class Library{

        ArrayList<Books>Book=new ArrayList<>();

       public void addbook(Books b){// add book
            Book.add(b);
            System.out.println("book added : "+ b);
    }

        void removeBook(int bookID) {
            for (int i = 0; i < Book.size(); i++) {
                if (Book.get(i).bookID == bookID) {
                    Book.remove(i);
                    System.out.println("Book removed");
                    return;
                }
            }

            System.out.println("book not available");
        }

        void Searchbook(int bookID) {
            for (Books b : Book) {
                if (b.bookID == bookID) {
                    System.out.println("Book found : " + bookID);
                    return;


                }
            }

            System.out.println("Book not found ");
        }
        void displayBooks() {

            if (Book.isEmpty()) {
                System.out.println("No books in library.");
            } else {
                System.out.println("Books in library:");
                for (Books b : Book) {
                    System.out.println(b);


                }
            }
        }
        }
        class LibrarySystem {

public static void main(String[] args) {

    Library lib=new Library();
    Scanner input=new Scanner(System.in);

    while(true) {
        System.out.println("\n===== Library Menu =====");
        System.out.println("1. Add Book");
        System.out.println("2. Remove Book");
        System.out.println("3. Search Book");
        System.out.println("4. Display Books");
        System.out.println("5. Exit");
        System.out.print("Enter choice: ");

        int choice =input.nextInt();

        switch (choice){
            case 1:
                System.out.println("Enter the book id: ");
                int id=input.nextInt();
                input.nextLine();
                System.out.print("Enter Book Title: ");
                String title = input.nextLine();

                System.out.print("Enter Author Name: ");
                String author = input.nextLine();

                lib.addbook(new Books(id, title, author));
                break;

            case 2:
                System.out.print("Enter Book ID to remove: ");
                int removeId = input.nextInt();
                lib.removeBook(removeId);
                break;

            case 3:
                System.out.print("Enter Book ID to search: ");
                int searchId = input.nextInt();
                lib.Searchbook(searchId);
                break;

            case 4:
                lib.displayBooks();
                break;

            case 5:
                System.out.println("Exiting...");
                return;

            default:
                System.out.println("Invalid choice!");
        }
    }
        }


}