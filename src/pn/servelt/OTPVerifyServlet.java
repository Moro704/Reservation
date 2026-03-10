package pn.servelt;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

import pn.metier.OTPService;

import java.io.IOException;
import java.sql.SQLException;

@WebServlet("/client/verify-otp")
public class OTPVerifyServlet extends HttpServlet {
    private OTPService otpService = new OTPService();

    // Affiche le formulaire de saisie OTP (GET)
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.getRequestDispatcher("/client/otp_verification.jsp").forward(request, response);
    }

    // Vérifie l’OTP (POST)
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String telephone = request.getParameter("telephone");
        String code = request.getParameter("code");

        try {
            boolean valid = otpService.verifyOTP(telephone, code);

            if (valid) {
                request.getSession().setAttribute("client_telephone", telephone);
                response.sendRedirect(request.getContextPath() + "/client/client_home.jsp");
            } else {
                request.setAttribute("error", "OTP invalide ou expiré !");
                request.setAttribute("telephone", telephone);
                request.getRequestDispatcher("/client/otp_verification.jsp").forward(request, response);
            }
        } catch (SQLException e) {
            e.printStackTrace();
            response.sendError(500, "Erreur serveur OTP");
        }
    }
}