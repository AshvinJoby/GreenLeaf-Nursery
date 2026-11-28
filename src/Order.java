import java.util.ArrayList;

public class Order {
    Customer customer;
    ArrayList<OrderItem> itemList;

    Order(Customer customer, ArrayList<OrderItem> order){
        this.customer = customer;
        this.itemList = order;
    }

    public Customer getCustomer() {
        return customer;
    }

    public ArrayList<OrderItem> getItemList() {
        return itemList;
    }

    public void setCustomer(Customer customer) {
        this.customer = customer;
    }

    public void setItemList(ArrayList<OrderItem> itemList) {
        this.itemList = itemList;
    }
}
