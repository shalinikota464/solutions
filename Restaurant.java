
import java.util.ArrayList;

class MenuItem {

    int itemId;
    String itemName;
    double price;

    MenuItem(int id, String name, double price) {
        this.itemId = id;
        this.itemName = name;
        this.price = price;
    }
}

class Customer {

    String customerName;

    Customer(String name) {
        this.customerName = name;
    }
}

class Order {

    Customer customer;
    ArrayList<MenuItem> items = new ArrayList<>();

    Order(Customer customer) {
        this.customer = customer;
    }

    void addItem(MenuItem item) {
        items.add(item);
        System.out.println(item.itemName + " added");
    }

    double calculateTotal() {

        double total = 0;

        for (MenuItem item : items) {
            total += item.price;
        }

        return total;
    }

    void displayBill() {

        double total = calculateTotal();

        System.out.println("\nCustomer: " + customer.customerName);

        for (MenuItem item : items) {
            System.out.println(item.itemName + " : " + item.price);
        }

        double discount = 0;

        if (total >= 1000) {
            discount = total * 0.10;
        }

        System.out.println("Total: " + total);
        System.out.println("Discount: " + discount);
        System.out.println("Final Bill: " + (total - discount));
    }
}

class Restaurant {

    public static void main(String[] args) {

        Customer c1 = new Customer("Shalini");

        MenuItem m1 = new MenuItem(1, "Pizza", 500);
        MenuItem m2 = new MenuItem(2, "Burger", 250);
        MenuItem m3 = new MenuItem(3, "Pasta", 400);

        Order order = new Order(c1);

        order.addItem(m1);
        order.addItem(m2);
        order.addItem(m3);

        order.displayBill();
    }
}