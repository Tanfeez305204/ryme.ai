package utils;

import java.sql.*;

public class dbmanage {

    static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(
            "jdbc:postgresql://13.203.10.238:5432/prod_backup",
            "postgres",
            "BeewiseBuzz@123"
        );
    }

    // ✅ Get partner_id based on full +91 phone number
    public static String getPartnerId(String phone) {
        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement("SELECT phone FROM partner WHERE phone = ?")) {
            ps.setString(1, phone);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return rs.getString("phone");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    public static boolean isUserPresent(String phone) {
        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement("SELECT COUNT(*) FROM partner WHERE phone = ?")) {
            ps.setString(1, phone);
            ResultSet rs = ps.executeQuery();
            rs.next();
            return rs.getInt(1) > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public static boolean isPartnerLocationPresent(String partnerId) {
        if (partnerId == null) return false;

        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement("SELECT COUNT(*) FROM partner_locations WHERE partner_id = ?")) {
            ps.setString(1, partnerId);
            ResultSet rs = ps.executeQuery();
            rs.next();
            return rs.getInt(1) > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public static void deleteUser(String phone) {
        try (Connection conn = getConnection()) {
            conn.setAutoCommit(false);

            String partnerId = getPartnerId(phone);

            // Log checks
            System.out.println("Attempting delete for phone: " + phone);
            System.out.println("Partner ID: " + partnerId);
            System.out.println("User exists? " + isUserPresent(phone));
            System.out.println("Partner location exists? " + isPartnerLocationPresent(partnerId));

            // Delete from partner_locations
            if (partnerId != null && isPartnerLocationPresent(partnerId)) {
                try (PreparedStatement ps = conn.prepareStatement("DELETE FROM partner_locations WHERE partner_id = ?")) {
                    ps.setString(1, partnerId);
                    ps.executeUpdate();
                }
            }

            // Delete from partner
            if (isUserPresent(phone)) {
                try (PreparedStatement ps = conn.prepareStatement("DELETE FROM partner WHERE phone = ?")) {
                    ps.setString(1, phone);
                    ps.executeUpdate();
                }
            }

            conn.commit(); // ✅ commit the transaction
            System.out.println("✅ User deleted successfully.");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
