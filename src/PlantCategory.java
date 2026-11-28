public class PlantCategory {
    String categoryName;
    double discount;
    String careTip;

    PlantCategory(String categoryName, double discount, String careTip){
        this.categoryName = categoryName;
        this.discount = discount;
        this.careTip = careTip;
    }

    public String getCategoryName() {
        return categoryName;
    }

    public double getDiscount() {
        return discount;
    }

    public String getCareTip() {
        return careTip;
    }

    public void setCategoryName(String categoryName) {
        this.categoryName = categoryName;
    }

    public void setDiscount(double discount) {
        this.discount = discount;
    }

    public void setCareTip(String careTip) {
        this.careTip = careTip;
    }
}
