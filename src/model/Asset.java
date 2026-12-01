package model;

// One piece of IT equipment
public class Asset {

    private String assetTag;
    private String name;
    private double purchasePrice;
    private String status;

    //New assets start as "Available"
    public Asset(String assetTag, String name, double purchasePrice) {
        this.assetTag = assetTag;
        this.name = name;
        this.purchasePrice = purchasePrice;
        this.status = "Available";
    }
    public String getAssetTag() {
        return assetTag;
    }
    public String getName() {
        return name;
    }
    public double getPurchasePrice() {
        return purchasePrice;
    }
    public String getStatus() {
        return status;
    }
    public void setName(String name) {
        this.name = name;
    }
    public void setPurchasePrice(double purchasePrice) {
        this.purchasePrice = purchasePrice;
    }
    public void setStatus(String status) {
        this.status = status;
    }
    //Used when an asset is printed
    public String toString() {
        return assetTag + " | " + name + " | £" + purchasePrice + " | " + status;
    }
}
