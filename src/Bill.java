import java.util.ArrayList;

public class Bill {
    Order order;
    PaymentMode paymentMode;
    double billingPrice;

    Bill(Order order, PaymentMode paymentMode){
        this.order = order;
        this.paymentMode = paymentMode;
    }

    public double processBill(){
        double subtotal = 0;
        ArrayList<OrderItem> orderItems = order.getItemList();

        for (OrderItem item : orderItems) {
            Plant plant = item.getPlant();
            double itemPrice = plant.getPricePerUnit() * item.getQuantity();
            subtotal += itemPrice * (1.0 - plant.getCategory().getDiscount());
        }

        // order discount if subtotal is more than 1,000
        if (subtotal > 1000){
            subtotal *= 0.9;
        }

        // customer discount
        billingPrice = subtotal * (1.0 - order.getCustomer().getDiscount());

        // GST
        billingPrice *= 1.05;

        // payment processing fee
        billingPrice *= (1.0 + paymentMode.getProcessing_fee_percent());

        return billingPrice;
    }

    public Order getOrder() {
        return order;
    }

    public PaymentMode getPaymentMode() {
        return paymentMode;
    }

    public double getBillingPrice() {
        return billingPrice;
    }

    public void setOrder(Order order) {
        this.order = order;
    }

    public void setPaymentMode(PaymentMode paymentMode) {
        this.paymentMode = paymentMode;
    }

    public void setBillingPrice(double billingPrice) {
        this.billingPrice = billingPrice;
    }
}
