public class Plant {

    int plantId;
    String name;
    double pricePerUnit;
    int stockQty;
    PlantCategory category;
    Supplier supplier;

    Plant(int plantId, String name, double pricePerUnit, int stockQty, PlantCategory category, Supplier supplier){
        this.plantId = plantId;
        this.name = name;
        this.pricePerUnit = pricePerUnit;
        this.stockQty = stockQty;
        this.category = category;
        this.supplier = supplier;
    }

    public int getPlantId() {
        return plantId;
    }

    public String getName() {
        return name;
    }

    public double getPricePerUnit() {
        return pricePerUnit;
    }

    public int getStockQty() {
        return stockQty;
    }

    public PlantCategory getCategory() {
        return category;
    }

    public Supplier getSupplier() {
        return supplier;
    }

    public void setPlantId(int plantId) {
        this.plantId = plantId;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setPricePerUnit(double pricePerUnit) {
        this.pricePerUnit = pricePerUnit;
    }

    public void setStockQty(int stockQty) {
        this.stockQty = stockQty;
    }

    public void setCategory(PlantCategory category) {
        this.category = category;
    }

    public void setSupplier(Supplier supplier) {
        this.supplier = supplier;
    }
}
