package logic;

//Keeps a history of every action, in the order they happened
public class AuditLog {

    private String[] entries;
    //How many slots are actually used, not the array's length
    private int count;

    public AuditLog() {
        entries = new String[5];
        count = 0;
    }
    //Adds an entry, making the array bigger first if there's no room
    public void add(String entry) {
        if (count == entries.length) {
            growArray();
        }
        entries[count] = entry;
        count++;
    }
    //Makes a new array twice the size and copies everything across
    private void growArray() {
        String[] bigger = new String[entries.length * 2];
        for (int i = 0; i < entries.length; i++) {
            bigger[i] = entries[i];
        }
        entries = bigger;
    }
    public int getCount() {
        return count;
    }
    public boolean isEmpty() {
        return count == 0;
    }
    //Returns null if the position doesn't exist, instead of crashing
    public String getEntry(int index) {
        if (index < 0 || index >= count) {
            return null;
        }
        return entries[index];
    }
}
