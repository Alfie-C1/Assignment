package model;

//A laptop is a type of asset
public class Laptop extends Asset {

    private int ramGb;

    public Laptop(String assetTag, String name, double purchasePrice, int ramGb) {
        super(assetTag, name, purchasePrice);
        this.ramGb = ramGb;
    }
    public String getType() {
        return "Laptop";
    }
    //Laptops lose value quickly
    public double getDepreciationRate() {
        return 0.25;
    }
    public int getRamGb() {
        return ramGb;
    }
    public void setRamGb(int ramGb) {
        this.ramGb = ramGb;
    }
    //Adds the laptop's own detail onto the normal asset info
    public String toString() {
        return super.toString() + " | " + ramGb + "GB RAM";
    }
}
