import java.util.*;
import java.util.HashMap;
import java.util.ArrayList;
void main() {

    Scanner sc = new Scanner(System.in);

    System.out.println("Welcome to GreenLeaf Nursery Management System");

    // Tentative program flow
    // START
    // 1. Set default plant categories, suppliers and default payment modes - DONE
    // 2. Add plants to storage - DONE
    // 3. Customer details
    // 4. Initiate order creation, and fill order with viable items - DONE
    // 5. Process the order and generate bill
    // 6. Generate and print report
    // END

    // default plant categories will be stored as a HashMap, where the name is the key
    HashMap<String, PlantCategory> plantCategories = new HashMap<>();

    // Category - indoor plant
    plantCategories.put("Indoor", new PlantCategory("Indoor", 0.0, "Keep in indirect sunlight, water weekly"));

    // Category - outdoor plant
    plantCategories.put("Outdoor", new PlantCategory("Outdoor", 0.0, "Needs full sunlight, water daily"));

    // Category - flowering plant
    plantCategories.put("Flowering", new PlantCategory("Flowering", 0.0, "Prune dead flowers, add compost monthly"));

    // Suppliers are stored as a HashMap, where the name is the key
    HashMap<String, Supplier> suppliers = new HashMap<>();

    suppliers.put("Plant Supplier", new Supplier(1, "Plant Supplier", 1122334455L));
    suppliers.put("Green Supplies", new Supplier(2, "Green Supplies", 3445566778L));
    suppliers.put("Garden Warehouse", new Supplier(3, "Garden Warehouse", 6677889900L));

    //payment modes are also stored with HashMap
    HashMap<String, PaymentMode> paymentModes = new HashMap<>();

    paymentModes.put("Cash", new PaymentMode("Cash", 0.0));
    paymentModes.put("UPI", new PaymentMode("Cash", 0.0));
    paymentModes.put("Card", new PaymentMode("Cash", 0.02));

    // plant inventory
    HashMap<String, Plant> inventory = new HashMap<>();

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

        inventory.put(plantName, new Plant(plantID, plantName, pricePerUnit, stockQty, plantCategory, plantSupplier));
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


}
