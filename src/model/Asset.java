package model;

// One piece of IT equipment
public class Asset {

    private String assetTag;
    private String name;
    private double purchasePrice;
    private String status;
    //null means nobody has it
    private StaffMember assignedTo;

    //New assets start as "Available"
    public Asset(String assetTag, String name, double purchasePrice) {
        this.assetTag = assetTag;
        this.name = name;
        this.purchasePrice = purchasePrice;
        this.status = "Available";
        this.assignedTo = null;
    }
    //Gives the asset to a staff member, only if it's available
    public boolean assignTo(StaffMember staff) {
        if (staff == null || !isAvailable()) {
            return false;
        }
        assignedTo = staff;
        status = "Assigned";
        return true;
    }
    //Takes the asset back, only if someone has it
    public boolean returnAsset() {
        if (assignedTo == null) {
            return false;
        }
        assignedTo = null;
        status = "Available";
        return true;
    }
    public boolean isAvailable() {
        return status.equals("Available");
    }
    public StaffMember getAssignedTo() {
        return assignedTo;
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
        String text = assetTag + " | " + name + " | £" + purchasePrice + " | " + status;
        if (assignedTo != null) {
            text += " to " + assignedTo.getName();
        }
        return text;
    }
}
