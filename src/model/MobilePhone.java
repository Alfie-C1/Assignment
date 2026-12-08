package model;

//A mobile phone is a type of asset
public class MobilePhone extends Asset {

    private String phoneNumber;

    public MobilePhone(String assetTag, String name, double purchasePrice, String phoneNumber) {
        super(assetTag, name, purchasePrice);
        this.phoneNumber = phoneNumber;
    }
    public String getType() {
        return "Mobile Phone";
    }
    //Phones go out of date fastest, 35% a year
    public double getDepreciationRate() {
        return 0.35;
    }
    public String getPhoneNumber() {
        return phoneNumber;
    }
    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }
    public String toString() {
        return super.toString() + " | " + phoneNumber;
    }
}
