package model;

//A member of staff who can be given IT equipment
public class StaffMember {

    private String staffId;
    private String name;
    private String department;

    public StaffMember(String staffId, String name, String department) {
        this.staffId = staffId;
        this.name = name;
        this.department = department;
    }
    public String getStaffId() {
        return staffId;
    }
    public String getName() {
        return name;
    }
    public String getDepartment() {
        return department;
    }
    public void setName(String name) {
        this.name = name;
    }
    public void setDepartment(String department) {
        this.department = department;
    }
    //Used when a staff member is printed
    public String toString() {
        return staffId + " | " + name + " | " + department;
    }
}
