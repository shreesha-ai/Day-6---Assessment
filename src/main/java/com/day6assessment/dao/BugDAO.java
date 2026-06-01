package com.day6assessment.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;

import com.day6assessment.models.Bug;
import com.day6assessment.utils.DBUtil;

public class BugDAO {

    // Insert Bug
    public void insertBug(Bug bug) {

        String sql = "INSERT INTO bugs(title, severity, assigned_to, status) VALUES (?, ?, ?, ?)";

        try (
                Connection con = DBUtil.getConnection();
                PreparedStatement ps = con.prepareStatement(sql)
        ) {

            ps.setString(1, bug.getTitle());
            ps.setString(2, bug.getSeverity());
            ps.setString(3, bug.getAssignedTo());
            ps.setString(4, "OPEN");

            ps.executeUpdate();

            System.out.println("Bug inserted successfully!");

        } catch (Exception e) {
            System.out.println("Error inserting bug: " + e.getMessage());
        }
    }

    // View All Bugs
    public void getAllBugs() {

        String sql = "SELECT * FROM bugs";

        try (
                Connection con = DBUtil.getConnection();
                Statement st = con.createStatement();
                ResultSet rs = st.executeQuery(sql)
        ) {

            System.out.println("\n===== BUG LIST =====");

            while (rs.next()) {

                System.out.println(
                        "ID: " + rs.getInt("id") +
                        ", Title: " + rs.getString("title") +
                        ", Severity: " + rs.getString("severity") +
                        ", Assigned To: " + rs.getString("assigned_to") +
                        ", Status: " + rs.getString("status")
                );
            }

        } catch (Exception e) {
            System.out.println("Error fetching bugs: " + e.getMessage());
        }
    }

    // Update Bug Status
    public void updateStatus(int id, String newStatus) {

        String sql = "UPDATE bugs SET status = ? WHERE id = ?";

        try (
                Connection con = DBUtil.getConnection();
                PreparedStatement ps = con.prepareStatement(sql)
        ) {

            ps.setString(1, newStatus);
            ps.setInt(2, id);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Status updated successfully!");
            } else {
                System.out.println("Bug not found.");
            }

        } catch (Exception e) {
            System.out.println("Error updating status: " + e.getMessage());
        }
    }

    // Delete Bug
    public void deleteBug(int id) {

        String sql = "DELETE FROM bugs WHERE id = ?";

        try (
                Connection con = DBUtil.getConnection();
                PreparedStatement ps = con.prepareStatement(sql)
        ) {

            ps.setInt(1, id);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Bug deleted successfully!");
            } else {
                System.out.println("Bug not found.");
            }

        } catch (Exception e) {
            System.out.println("Error deleting bug: " + e.getMessage());
        }
    }
}