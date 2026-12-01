package logic;
import java.util.ArrayList;
import model.Asset;

//Stores all the assets and handles adding and finding them
public class Inventory {

    private ArrayList<Asset> assets;

    public Inventory() {
        assets = new ArrayList<Asset>();
    }
    //Adds an asset
    public boolean addAsset(Asset asset) {
        if (asset == null || tagExists(asset.getAssetTag())) {
            return false;
        }
        assets.add(asset);
        return true;
    }
    //Returns the asset with this tag
    public Asset findByTag(String tag) {
        String searchTag = tag.trim().toUpperCase();
        for (Asset asset : assets) {
            if (asset.getAssetTag().equals(searchTag)) {
                return asset;
            }
        }
        return null;
    }
    //Tags must be unique
    public boolean tagExists(String tag) {
        return findByTag(tag) != null;
    }
    public int getCount() {
        return assets.size();
    }
    //Gets one asset by position
    public Asset getAssetAt(int index) {
        return assets.get(index);
    }
}
