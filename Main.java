import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    private static ArrayList<Complaint> complaints = new ArrayList<>();
    private static Scanner sc = new Scanner(System.in);
    private static Admin systemAdmin = new Admin("Allen Abishai", "104000");

    public static void main(String[] args) {
        System.out.println("**---------------   Welcome to the Community Complaint Management System    ---------------**");

        boolean exit = false;
        while (!exit) {
            System.out.println("----- Main Menu -----");
            System.out.println("1. Submit a new complaint");
            System.out.println("2. View all complaints");
            System.out.println("3. Admin review");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");

            String choice = sc.nextLine();

            switch (choice) {
                case "1":
                    submitComplaint();
                    break;
                case "2":
                    viewComplaints();
                    break;
                case "3":
                    adminReview();
                    break;
                case "4":
                    exit = true;
                    System.out.println("Thank You");
                    break;
                default:
                    System.out.println("Invalid choice");
            }
        }
        sc.close();
    }

    private static void submitComplaint() {
        System.out.println("----- Complaint Submission -----");
        System.out.print("Enter your name: ");
        String name = sc.nextLine();
        System.out.print("Enter your phone number: ");
        String phone = sc.nextLine();
        User newComplainant = new User(name, phone);
        
        System.out.print("Enter complaint description: ");
        String desc = sc.nextLine();
        
        Complaint newComplaint = new Complaint(newComplainant, desc);
        complaints.add(newComplaint);
        System.out.println("Complaint registered successfully");
        newComplaint.show();
    }

    private static void viewComplaints() {
        System.out.println("--- All Complaints ---");
        if (complaints.isEmpty()) {
            System.out.println("No complaints have been submitted");
        } else {
            for (Complaint c : complaints) {
                System.out.println("**********   --------------------    **********");
                c.show();
            }
            System.out.println("**********     --------------------     **********");
        }
    }

    private static void adminReview() {
        System.out.println("----- Admin Review -----");
         System.out.print("Enter Admin Phone Number: ");
        String adminPhone = sc.nextLine();

        if (systemAdmin.getPhone().equals(adminPhone)) {
            System.out.println("Login successfull");
            
            viewComplaints();

            if (complaints.isEmpty()) {
                System.out.println("No complaints to review.");
                return;
            }
            
            System.out.print("Enter the phone number of the user who submitted the complaint: ");
            String phoneToCheck = sc.nextLine();
            
            Complaint complaintToReview = null;
            for (Complaint c : complaints) {
                if (c.getComplainer().getPhone().equalsIgnoreCase(phoneToCheck)) { 
                    complaintToReview = c;
                    break;
                }
            }

            if (complaintToReview != null) {
                System.out.println("Found complaint. Current status: " + complaintToReview.getStatus());
                System.out.print("Enter new status ");
                String newStatus = sc.nextLine();
                systemAdmin.reviewComplaint(complaintToReview, newStatus);
            } else {
                System.out.println("No complaint found for that phone number.");
            }
        } else {
            System.out.println("Authentication failed. Invalid phone number.");
        }
    }
}