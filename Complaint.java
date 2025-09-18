public class Complaint {
    private User complainer;
    private String desc;
    private String status;

    public Complaint(User complainer, String desc) {
        this.complainer = complainer;
        this.desc = desc;
        this.status = "Pending";
    }

    public User getComplainer() {
        return complainer;
    }

    public String getDesc() {
        return desc;
    }

    public String getStatus() {
        return status;
    }

  
    public void setStatus(String status) {
        this.status = status;
    }

    public void show() {
        System.out.println("Complaint by: " + complainer.getName());
        System.out.println("Description: " + desc);
        System.out.println("Status: " + status);
    }
}