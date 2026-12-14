package logic;
import java.util.ArrayList;
import model.Asset;
import model.StaffMember;

//Stores all the assets and staff
public class Inventory {

    private ArrayList<Asset> assets;
    private ArrayList<StaffMember> staff;

    public Inventory() {
        assets = new ArrayList<Asset>();
        staff = new ArrayList<StaffMember>();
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
    //Adds a staff member
    public boolean addStaff(StaffMember member) {
        if (member == null || findStaffById(member.getStaffId()) != null) {
            return false;
        }
        staff.add(member);
        return true;
    }
    //Returns the staff member with this ID
    public StaffMember findStaffById(String staffId) {
        String searchId = staffId.trim().toUpperCase();
        for (StaffMember member : staff) {
            if (member.getStaffId().equals(searchId)) {
                return member;
            }
        }
        return null;
    }
    public int getStaffCount() {
        return staff.size();
    }
    public StaffMember getStaffAt(int index) {
        return staff.get(index);
    }
    //Adds up what every asset cost
    public double getTotalPurchaseValue() {
        double total = 0;
        for (Asset asset : assets) {
            total += asset.getPurchasePrice();
        }
        return total;
    }
    //Adds up what every asset will be worth after a number of years
    public double getTotalValueAfter(int years) {
        double total = 0;
        for (Asset asset : assets) {
            total += asset.getValueAfter(years);
        }
        return Math.round(total * 100) / 100.0;
    }
    //Counts how many assets have a given status
    public int countByStatus(String status) {
        int count = 0;
        for (Asset asset : assets) {
            if (asset.getStatus().equals(status)) {
                count++;
            }
        }
        return count;
    }
    //Counts how many assets a staff member currently has
    public int countAssetsFor(StaffMember member) {
        int count = 0;
        for (Asset asset : assets) {
            if (asset.getAssignedTo() == member) {
                count++;
            }
        }
        return count;
    }
}
