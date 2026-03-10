package pn.doa;

import java.sql.*;
import java.time.LocalDateTime;
import java.util.UUID;

import pn.metier.DBReservation;


public class OTPDAO {

    public void saveOTP(String telephone, String code, LocalDateTime expiresAt) throws SQLException {
        String sql = "INSERT INTO otp_codes (telephone, code, expires_at) VALUES (?, ?, ?)";
        DBReservation db=new DBReservation();
        try (Connection conn =db.seconnecter();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, telephone);
            ps.setString(2, code);
            ps.setTimestamp(3, Timestamp.valueOf(expiresAt));
            ps.executeUpdate();
        }
    }

    public ResultSet findOTP(String telephone, String code) throws SQLException {
        String sql = "SELECT * FROM otp_codes WHERE telephone = ? AND code = ?";
        DBReservation db=new DBReservation();
        Connection conn = db.seconnecter();
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setString(1, telephone);
        ps.setString(2, code);
        return ps.executeQuery(); // Le ResultSet doit être fermé après usage
    }

    public void markOTPUsed(String id) throws SQLException {
    	
        String sql = "UPDATE otp_codes SET is_used = true WHERE id = ?";
        DBReservation db=new DBReservation();
        try (Connection conn =db.seconnecter();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setObject(1, UUID.fromString(id));
            ps.executeUpdate();
        }
    }
}