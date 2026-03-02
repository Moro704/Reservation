package pn.metier;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;


public class DBReservation {

	public Connection seconnecter() {
		//Initialiser une connexion
		Connection cnx=null;
		
		//definir les paramÃ¨tres de connexion
		String url = "jdbc:postgresql://aws-1-eu-north-1.pooler.supabase.com:6543/postgres?sslmode=require";
		String user = "postgres.lnbfkdvmjpkxtzhizfhr";
		String pwd="Ticke2026#Mali";
		
		//Charger le pilote de MySQL
		try {
			Class.forName("org.postgresql.Driver");
			System.out.println("Driver Compatible !");
		} catch (ClassNotFoundException e) {
			System.out.println("Driver non Compatible !");
			e.printStackTrace();
		}
		//Ouvrir la connexion
		try {
			cnx=DriverManager.getConnection(url,user,pwd);
			if(cnx!=null) System.out.println("Connexion etablie avec supabases !");
			else System.out.println("Connexion non etablie !");	
		} 
		catch (SQLException e) {
			System.out.println("Connexion problème  !");	
			e.printStackTrace();
		}
		return cnx;
	}

	public static void main(String [] arg) {
		new DBReservation().seconnecter();
	}
}
