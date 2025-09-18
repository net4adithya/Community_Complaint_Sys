public class Admin extends User {
    public Admin(String name, String phone) {
        super(name,phone);
    }

    public void reviewComplaint(Complaint complaint, String newStatus) {
        System.out.println("Admin " + getPhone() + " is reviewing complaint");
        complaint.setStatus(newStatus);
        System.out.println("Status of complaint updated to: " + newStatus);
    }
}