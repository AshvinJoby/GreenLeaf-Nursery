public class OrderItem {
    Plant plant;
    int quantity;

    OrderItem(Plant plant, int quantity){
        this.plant = plant;
        this.quantity = quantity;
    }

    public Plant getPlant() {
        return plant;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setPlant(Plant plant) {
        this.plant = plant;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }
}
