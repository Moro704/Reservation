package pn.servelt;

import java.io.IOException;
import java.net.URLEncoder;
import java.util.UUID;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import pn.metier.Utilisateur;
import pn.services.UserService;



/**
 * Servlet implementation class Registrer
 */
@WebServlet("/Registrer")
public class Registrer extends HttpServlet {
	private static final long serialVersionUID = 1L;
	 private static final String VUE="/Inscriptionfrm.jsp";
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public Registrer() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
        request.getServletContext().getRequestDispatcher(VUE).forward(request, response);
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String nom=request.getParameter("nom");
		String email=request.getParameter("email");
		String phone=request.getParameter("phone");
		String Motdepass=request.getParameter("Motdepass");
		String role=request.getParameter("role");
		String statut=request.getParameter("statut");
	    String Organisationid=request.getParameter("organisationid");
		
		
		Utilisateur user= new Utilisateur();
		 UUID organisationid = UUID.fromString(Organisationid);
		 
		    
		user.setNom(nom);
		user.setEmail(email);
		user.setTelephone(phone);
		user.setMotDePasse(Motdepass);
		user.setRole(role);
		user.setStatut(statut);
		user.setOrganisationId(organisationid);
		 UserService userservice = new  UserService();
		 boolean succes=userservice.register(user);
		 if(succes) {
			    String message = java.net.URLEncoder.encode("Inscription réussie ! Vous pouvez vous connecter.", "UTF-8");
			    response.sendRedirect("Loginfrm.jsp?success=" + message);
			} else {
			    String error = java.net.URLEncoder.encode("Cet email est déjà utilisé", "UTF-8");
			    response.sendRedirect("Inscriptionfrm.jsp?error=" + error);
			}
		
		
	}
	}


