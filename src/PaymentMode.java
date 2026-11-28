public class PaymentMode {
    String paymentMode;
    double processing_fee_percent;

    PaymentMode(String paymentMode, double processing_fee_percent){
        this.paymentMode = paymentMode;
        this.processing_fee_percent = processing_fee_percent;
    }

    public String getPaymentMode() {
        return paymentMode;
    }

    public double getProcessing_fee_percent() {
        return processing_fee_percent;
    }

    public void setPaymentMode(String paymentMode) {
        this.paymentMode = paymentMode;
    }

    public void setProcessing_fee_percent(double processing_fee_percent) {
        this.processing_fee_percent = processing_fee_percent;
    }
}
