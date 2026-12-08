package model;

//A monitor is a type of asset
public class Monitor extends Asset {

    private int screenSizeInches;

    public Monitor(String assetTag, String name, double purchasePrice, int screenSizeInches) {
        super(assetTag, name, purchasePrice);
        this.screenSizeInches = screenSizeInches;
    }
    public String getType() {
        return "Monitor";
    }
    //Monitors last longer, so only 15% a year
    public double getDepreciationRate() {
        return 0.15;
    }
    public int getScreenSizeInches() {
        return screenSizeInches;
    }
    public void setScreenSizeInches(int screenSizeInches) {
        this.screenSizeInches = screenSizeInches;
    }
    public String toString() {
        return super.toString() + " | " + screenSizeInches + " inch";
    }
}
