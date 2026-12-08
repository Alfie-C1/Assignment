package model;

// One piece of IT equipment
public abstract class Asset implements Depreciable {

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
    //Each subclass says what type it is
    public abstract String getType();

    //Takes the rate off once per year
    public double getValueAfter(int years) {
        double value = purchasePrice;
        for (int i = 0; i < years; i++) {
            value = value - (value * getDepreciationRate());
        }
        //Rounds to 2 decimal places (pence)
        return Math.round(value * 100) / 100.0;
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
        String text = getType() + " | " + assetTag + " | " + name + " | £" + purchasePrice + " | " + status;
        if (assignedTo != null) {
            text += " to " + assignedTo.getName();
        }
        return text;
    }
}
