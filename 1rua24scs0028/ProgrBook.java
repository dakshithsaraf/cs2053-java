class Book
{
public String title;
public String author;
public String isbn;
public double price;
public Book(String title, String author, String isbn, double price)
{
this.title= title;
this.author= author;
this.isbn= isbn;
this.price= price;
}
public void display()
{
System.out.println("Book title is " + title);
System.out.println("Author"+ author);
System.out.println("ISBN "+ isbn);
System.out.println("price: $ "+ price);
}
}
public class Progrbook
{
public static void main(String[] args)
{
Book book1 =new Book("Clean code", "R.D.J", "A",32.88);
book1.display();
}
}