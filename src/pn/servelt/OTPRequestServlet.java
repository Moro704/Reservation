package pn.servelt;


import pn.metier.OTPService;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.sql.SQLException;

@WebServlet("/client/request-otp")
public class OTPRequestServlet extends HttpServlet {
    private OTPService otpService = new OTPService();

    // Affiche le formulaire (GET)
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.getRequestDispatcher("/client/client_login.jsp").forward(request, response);
    }

    // Traite le formulaire (POST)
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String telephone = request.getParameter("telephone");

        try {
            otpService.sendOTP(telephone);
            request.setAttribute("telephone", telephone);
            request.getRequestDispatcher("/client/otp_verification.jsp").forward(request, response);
        } catch (SQLException e) {
            e.printStackTrace();
            response.sendError(500, "Erreur serveur OTP");
        }
    }
}