public class Customer {
    String name;
    long phoneNo;
    String membershipType;
    double discount;

    Customer(String name, long phoneNo, String membershipType){
        this.name = name;
        this.phoneNo = phoneNo;
        this.membershipType = membershipType;

        if(membershipType.equals("Member")){
            discount = 0.05;
        }
        else{
            discount = 0;
        }
    }

    public String getName() {
        return name;
    }

    public long getPhoneNo() {
        return phoneNo;
    }

    public String getMembershipType() {
        return membershipType;
    }

    public double getDiscount() {
        return discount;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setPhoneNo(long phoneNo) {
        this.phoneNo = phoneNo;
    }

    public void setMembershipType(String membershipType) {
        this.membershipType = membershipType;
    }

    public void setDiscount(double discount) {
        this.discount = discount;
    }
}
