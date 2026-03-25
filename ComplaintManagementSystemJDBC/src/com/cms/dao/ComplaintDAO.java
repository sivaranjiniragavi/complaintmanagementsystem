package com.cms.dao;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import com.cms.db.DBConnection;
import com.cms.model.Complaint;

public class ComplaintDAO {
	 public void addComplaint(Complaint c) {
	        try {
	            Connection con = DBConnection.getConnection();
	            String query = "INSERT INTO complaints(name, issue, status) VALUES (?, ?, ?)";
	            PreparedStatement ps = con.prepareStatement(query);
	            ps.setString(1, c.getName());
	            ps.setString(2, c.getIssue());
	            ps.setString(3, c.getStatus());
	            ps.executeUpdate();
	            System.out.println("Complaint Added!");
	        } catch (Exception e) {
	            e.printStackTrace();
	        }
	    }

	    public void viewComplaints() {
	        try {
	            Connection con = DBConnection.getConnection();
	            String query = "SELECT * FROM complaints";
	            PreparedStatement ps = con.prepareStatement(query);
	            ResultSet rs = ps.executeQuery();

	            while (rs.next()) {
	                System.out.println(
	                    rs.getInt("id") + " | " +
	                    rs.getString("name") + " | " +
	                    rs.getString("issue") + " | " +
	                    rs.getString("status")
	                );
	            }
	        } catch (Exception e) {
	            e.printStackTrace();
	        }
	    }

}
