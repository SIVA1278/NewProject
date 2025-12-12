

class book {

    int bookID;
    String Title ;
    String Author;
    boolean isAvailable;

    book(int bookID, String Title, String Author, boolean isAvailable) {
        this.bookID = bookID;
        this.Title = Title;
        this.Author = Author;
        this.isAvailable = isAvailable;
    }

    void display(){
        System.out.print("Book ID: " + bookID);
        System.out.println();
        System.out.print("Title  : " + Title);
        System.out.println();
        System.out.print("Author : " + Author);
        System.out.println();
        System.out.print("Available: " + isAvailable);
        System.out.println();

    }
}
   class Librarys {

       book[] books = new book[5];

       void addBook(int index, book b){
           books[index] = b;

   }
   void display(){
           for(int i=0;i< books.length;i++){

               if (books[i]!=null){
                   books[i].display();

               }


           }
   }
}
public class Main {
    public static void main(String[] args) {

        Librarys store=new Librarys();
        book b1=new book(1, "Java Programming", "James Gosling", true);
        book b2 =new book(2, "java game" , "azaki" , true);
        book b3=new book(3, "life is gold","ram",false);


        store.addBook(0,b1);
        store.addBook(1,b2);
        store.addBook(2,b3);


        store.display();




    }


    }