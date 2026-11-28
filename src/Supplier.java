public class Supplier {
    int supplierId;
    String name;
    long phoneNo;

    Supplier(int supplierId, String name, long phoneNo){
        this.supplierId = supplierId;
        this.name = name;
        this.phoneNo = phoneNo;
    }

    public int getSupplierId() {
        return supplierId;
    }

    public String getName() {
        return name;
    }

    public long getPhoneNo() {
        return phoneNo;
    }

    public void setSupplierId(int supplierId) {
        this.supplierId = supplierId;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setPhoneNo(long phoneNo) {
        this.phoneNo = phoneNo;
    }
}
