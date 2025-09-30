class Product {
String name;
double price;
// Superclass constructor
Product(String name, double price) {
this.name = name;
this.price = price;
System.out.println("Product created: " + name + " with price $" + price);
}
void showPrice() {
System.out.println("Original Price: $" + price);
}
}
class DiscountedProduct extends Product {
double discount; // in percentage
double price; // hides the parent class field
// Subclass constructor
DiscountedProduct(String name, double price, double discount) {
super(name, price); // calling parent constructor
this.discount = discount;
this.price = price - (price * discount / 100); // discounted price
System.out.println("Discount applied: " + discount + "%");
}

void showPrice() {
System.out.println("Discounted Price: $" + price);
System.out.println("Using super to access original price: $" + super.price);
super.showPrice(); // also calls parent’s showPrice() method
}
}

public class SuperRealExample {
public static void main(String[] args) {
DiscountedProduct dp = new DiscountedProduct("Laptop", 50000, 10);
dp.showPrice();
}
}