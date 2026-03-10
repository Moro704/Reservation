package pn.metier;


import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDateTime;
import java.util.Random;

import pn.doa.OTPDAO;

public class OTPService {
    private static final int OTP_VALIDITY_MINUTES = 5;
    private OTPDAO otpDAO = new OTPDAO();

    public String generateOTP() {
        Random random = new Random();
        int otp = 100000 + random.nextInt(900000);
        return String.valueOf(otp);
    }

    public void sendOTP(String telephone) throws SQLException {
        String code = generateOTP();
        LocalDateTime expiresAt = LocalDateTime.now().plusMinutes(OTP_VALIDITY_MINUTES);
        otpDAO.saveOTP(telephone, code, expiresAt);

        // TODO : appeler API SMS pour envoyer le code
        System.out.println("OTP pour " + telephone + " : " + code);
    }

    public boolean verifyOTP(String telephone, String code) throws SQLException {
        try (ResultSet rs = otpDAO.findOTP(telephone, code)) {
            if (rs.next()) {
                boolean isUsed = rs.getBoolean("is_used");
                LocalDateTime expiresAt = rs.getTimestamp("expires_at").toLocalDateTime();
                String id = rs.getObject("id").toString();

                if (isUsed || expiresAt.isBefore(LocalDateTime.now())) {
                    return false;
                }

                otpDAO.markOTPUsed(id);
                return true;
            }
        }
        return false;
    }
}