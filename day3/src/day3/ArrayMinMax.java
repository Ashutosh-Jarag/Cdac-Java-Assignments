package day3;

class Book {
    private int bookId;
    private String title;
    private float price;
    static int count;

    static {
        count = 0;
    }

    public Book(String title, int price) {
        count++;
        bookId = count;
        this.title = title;
        this.price = price;
    }

    public Book() {
        count++;
        bookId = count;
        title = "GOT";
        price = 200000;

    }

    public void display() {
        System.out.println("BookID : " + bookId);
        System.out.println("Title :" + title);
        System.out.println("Price :" + price);
    }

    public void setPrice(float price) {
        this.price = price;
    }
}

public class ArrayMinMax {
    public static void main(String[] args) {

        System.out.println(" ---- BOOK 1 ----");
        Book b1 = new Book("ONE", 20000);
        b1.display();

        System.out.println("---- BOOK 2 ----");
        Book b2 = new Book();
        b2.display();

        // Set Price USE
        Book b4 = new Book();
        b4.setPrice(2000000);

        System.out.println("-------- Using ArrayObjects -------- ");
        Book[] b3 = new Book[3];
        b3[0] = new Book("ABCD", 100);
        b3[1] = new Book("FDFGD", 222);
        b3[2] = new Book("QXYZ", 200);

        System.out.println("-------- All Data --------");
        for (int i = 0; i < b3.length; i++) {
            b3[i].display();
            System.out.println("--------------------------");

        }

        // max price
        // System.out.println(" --------------------");
        // System.out.println("Max Price");
        // Book1 maxprice = b3[0];
        // for (int i = 1; i < b3.length - 1; i++) {
        // if (b3[i].price > maxprice.price) {
        // maxprice = b3[i];
        // }

        // }
        // maxprice.display();

    }

}