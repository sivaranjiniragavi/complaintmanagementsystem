package com.cms.app;
import java.util.Scanner;

import com.cms.dao.ComplaintDAO;
import com.cms.model.Complaint;

public class MainApp {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
        ComplaintDAO dao = new ComplaintDAO();

        while (true) {
            System.out.println("\n1. Add Complaint");
            System.out.println("2. View Complaints");
            System.out.println("3. Exit");

            System.out.print("Enter choice: ");
            int ch = sc.nextInt();
            sc.nextLine();

            switch (ch) {
                case 1:
                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Issue: ");
                    String issue = sc.nextLine();

                    Complaint c = new Complaint(name, issue, "Pending");
                    dao.addComplaint(c);
                    break;

                case 2:
                    dao.viewComplaints();
                    break;

                case 3:
                    System.out.println("Exiting...");
                    System.exit(0);
            }
        }

	}

}
