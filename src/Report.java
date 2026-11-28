import java.util.ArrayList;

public class Report {
    Customer customer;
    Bill bill;
    ArrayList<String> report = new ArrayList<>();
    int billLength;

    Report(Customer customer, Bill bill){
        this.customer = customer;
        this.bill = bill;
        billLength = 0;
    }

    public void generateReport(){

        // Customer details
        report.add("Customer name : " + customer.getName());
        report.add("Customer phone number : " + customer.getPhoneNo());
        report.add("Customer membership type : " + customer.getMembershipType());
        report.add("Customer discount : " + customer.getDiscount());

        // Itemized bill
        Order order = bill.order;

        for (OrderItem item : order.itemList){
            Plant plant = item.getPlant();
            report.add("Plant ID : " + plant.getPlantId());
            report.add("Plant ID : " + plant.getCategory().getCategoryName());
            report.add("Plant name : " + plant.getName());
            report.add("Quantity : " + item.getQuantity());

            if (item.plant.stockQty <= 5){
                report.add("Warning : Plant ID " + plant.getPlantId() + "has low stock!");
            }

            report.add("Care tip : " + plant.category.getCareTip());

            billLength += 1;
        }

        report.add("Bill amount : " + bill.getBillingPrice());
        report.add("Payment mode : " + bill.getPaymentMode().getPaymentMode());

    }

    public Customer getCustomer() {
        return customer;
    }

    public Bill getBill() {
        return bill;
    }

    public ArrayList<String> getReport() {
        return report;
    }

    public int getBillLength() {
        return billLength;
    }

    public void setCustomer(Customer customer) {
        this.customer = customer;
    }

    public void setBill(Bill bill) {
        this.bill = bill;
    }

    public void setReport(ArrayList<String> report) {
        this.report = report;
    }

    public void setBillLength(int billLength) {
        this.billLength = billLength;
    }

}
