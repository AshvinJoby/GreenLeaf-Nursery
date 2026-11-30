import java.util.*;
import java.util.HashMap;
import java.util.ArrayList;
void main() {

    Scanner sc = new Scanner(System.in);

    System.out.println("Welcome to GreenLeaf Nursery Management System");

    // default plant categories will be stored as a HashMap, where the name is the key
    HashMap<String, PlantCategory> plantCategories = new HashMap<>();

    // Category - indoor plant
    plantCategories.put("Indoor", new PlantCategory("Indoor", 0.0, "Keep in indirect sunlight, water weekly"));

    // Category - outdoor plant
    plantCategories.put("Outdoor", new PlantCategory("Outdoor", 0.05, "Needs full sunlight, water daily"));

    // Category - flowering plant
    plantCategories.put("Flowering", new PlantCategory("Flowering", 0.1, "Prune dead flowers, add compost monthly"));

    // Suppliers are stored as a HashMap, where the name is the key
    HashMap<String, Supplier> suppliers = new HashMap<>();

    suppliers.put("Plant Supplier", new Supplier(1, "Plant Supplier", 1122334455L));
    suppliers.put("Green Supplies", new Supplier(2, "Green Supplies", 3445566778L));
    suppliers.put("Garden Warehouse", new Supplier(3, "Garden Warehouse", 6677889900L));

    //payment modes are also stored in a HashMap
    HashMap<String, PaymentMode> paymentModes = new HashMap<>();

    paymentModes.put("Cash", new PaymentMode("Cash", 0.0));
    paymentModes.put("UPI", new PaymentMode("UPI", 0.0));
    paymentModes.put("Card", new PaymentMode("Card", 0.02));

    // plant inventory
    HashMap<String, Plant> plantInventory = new HashMap<>();

    System.out.print("Enter the number of plants in inventory : ");
    int n = Integer.parseInt(sc.nextLine());
    System.out.println();

    for(int i = 1; i <= n; i++){
        System.out.print("Enter ID for plant no. " + i + " : ");
        int plantID = Integer.parseInt(sc.nextLine());

        System.out.print("Enter name for plant no. " + i + " : ");
        String plantName = sc.nextLine();

        System.out.print("Enter price per unit for plant no. " + i + " : ");
        double pricePerUnit= Double.parseDouble(sc.nextLine());

        System.out.print("Enter stock quantity for plant no. " + i + " : ");
        int stockQty = Integer.parseInt(sc.nextLine());

        PlantCategory plantCategory = null;

        while(plantCategory == null){
            System.out.print("Enter category for plant no. " + i + " : ");
            String category = sc.nextLine();

            if (plantCategories.containsKey(category)){
                plantCategory = plantCategories.get(category);
            }
            else{
                System.out.println("Enter a valid plant category.");
            }
        }
        Supplier plantSupplier = null;

        while(plantSupplier == null){
            System.out.print("Enter the supplier for plant no. " + i + " : ");
            String supplier = sc.nextLine();

            if (suppliers.containsKey(supplier)){
                plantSupplier = suppliers.get(supplier);
            }
            else{
                System.out.println("Enter a valid supplier.");
            }
        }

        plantInventory.put(plantName, new Plant(plantID, plantName, pricePerUnit, stockQty, plantCategory, plantSupplier));
        System.out.println();
    }

    // Customer details
    System.out.println("Enter customer details : ");

    System.out.print("Enter customer name : ");
    String customerName = sc.nextLine();

    System.out.print("Enter customer phone no. : ");
    long customerPhone = Long.parseLong(sc.nextLine());

    String membershipType = null;

    while(membershipType == null){
        System.out.print("Enter customer membership type : ");
        membershipType = sc.nextLine();

        if(!membershipType.equals("Regular") && !membershipType.equals("Member")){
            System.out.println("Membership type is not available");
            membershipType = null;
        }
    }

    Customer customer = new Customer(customerName, customerPhone, membershipType);

    System.out.println("ORDER CREATION");

    ArrayList<OrderItem> orderItems = new ArrayList<>();

    while(true){

        System.out.println("Adding order item");

        System.out.print("Enter plant name : ");
        String itemName = sc.nextLine();

        if(!plantInventory.containsKey(itemName)){
            System.out.println("Plant is not available in inventory");
            continue;
        }

        //plant is available in inventory
        Plant itemPlant = plantInventory.get(itemName);

        System.out.print("Enter desired quantity : ");
        int itemQty = Integer.parseInt(sc.nextLine());

        if(itemQty > itemPlant.getStockQty() || itemPlant.getStockQty() <= 0){
            System.out.println("Stock of plant is not available");
            continue;
        }

        // add order item to order
        itemPlant.setStockQty(itemPlant.getStockQty() - itemQty);
        orderItems.add(new OrderItem(itemPlant, itemQty));

        System.out.println("End order creation? (Press Y to end)");
        String ch = sc.nextLine();

        if(ch.equalsIgnoreCase("Y")){
            break;
        }

    }

    Order order = new Order(customer, orderItems);

    //Processing order and generating bill

    String chosenPaymentMode = null;

    while(chosenPaymentMode == null){
        System.out.print("Choose payment mode : ");
        chosenPaymentMode = sc.nextLine();

        if(!paymentModes.containsKey(chosenPaymentMode)){
            System.out.println("Invalid payment mode");
            chosenPaymentMode = null;
        }
    }

    Bill bill = new Bill(order, paymentModes.get(chosenPaymentMode));
    double billingPrice = bill.processBill();

    // report generation

    System.out.println("REPORT");

    // Customer details
    System.out.println("Customer name : " + customer.getName());
    System.out.println("Customer phone number : " + customer.getPhoneNo());
    System.out.println("Customer membership type : " + customer.getMembershipType());
    System.out.println("Customer discount : " + customer.getDiscount());

    // Itemized bill
    for (OrderItem item : order.itemList){
        Plant plant = item.getPlant();
        System.out.println("Plant ID : " + plant.getPlantId());
        System.out.println("Plant name : " + plant.getName());
        System.out.println("Plant Category : " + plant.getCategory().getCategoryName());
        System.out.println("Quantity : " + item.getQuantity());
        System.out.println("Care tip : " + plant.category.getCareTip());

        if (item.plant.stockQty <= 5){
            System.out.println("Warning : Plant ID " + plant.getPlantId() + " has low stock!");
        }
    }

    System.out.printf("Bill amount : ₹%.2f%n", billingPrice);
    System.out.println("Payment mode : " + chosenPaymentMode);

    sc.close();
    // END
}
