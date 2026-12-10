package leModele;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
<<<<<<< HEAD
import java.util.ArrayList;

import classMetier.Taille;

public class Modele {
	private static Connection connexion = null;
	private static Statement st = null;
	private static ResultSet rs = null;
	private static PreparedStatement pst = null;
	
	/*
	 * CONNEXION A LA BDD
	 */
	
	public static void connexion() { 
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			
			connexion = DriverManager.getConnection("jdbc:mysql://172.16.203.101/Fripouille?zeroDateTimeBehavior=CONVERT_TO_NULL&serverTimezone=UTC", "sio", "slam");
			st = connexion.createStatement(); //objet qui va nous permettre d'executé des requete

		}
	 
		catch(ClassNotFoundException erreur) {
			System.out.println("Le driver n'est pas chargé");
	
		}
		
		catch(SQLException erreurConnection) {
			System.out.println("Connexion ko ou erreur sql");
			erreurConnection.printStackTrace();
		}
	 }
	
	/*
	 * 
	 *----------------------Patie utlisateur ---------------------------------
	 *
	 */
	
	
	//-----------------CONNEXION DE L'UTLISATEUR-------------------- 
	public static boolean verifUser(String login, String mdp) {
		String req=null;
		Boolean rep = false;
		
		try {
			req="SELECT COUNT(*) FROM user WHERE login = ? AND mdp = ?;";
	        pst = connexion.prepareStatement(req);
	        pst.setString(1, login);
	        pst.setString(2, mdp);
	        
			rs = pst.executeQuery();
	        rs.next();
			if (rs.getInt(1) > 0) {
				//l'utlisateur existe et affiffage de la page principale
				rep = true;
			}
			rs.close();
			pst.close();
		}catch(SQLException erreurVerifUser){
			System.out.println("Erreur lors de la connexion");
		}
		return rep;
	}
	
	public static String getLoginUser(String login, String mdp) {
		String req = null;
		String rep = null;
		try {
			req= ("SELECT  login FROM user WHERE login = ? AND mdp = ?;");
			pst = connexion.prepareStatement(req);
			pst.setString(1, login);
			pst.setString(2, mdp);
			
			rs = pst.executeQuery();
			if(rs.next()) {
				rep = rs.getString(1);
			}
			rs.close();
			pst.close();
			
		}catch(SQLException erreurConnexionUser) {
			System.out.println("probleme lors de l'affichage ");
		}
		return rep;		
	}
	
	
	//-----------RECHERCHER DU ROLE DE L'UTILISATEUR-------------------------
	public static String getRole(String login, String mdp) {
		String req = null;
		String rep = null;
		try {
			req= ("SELECT  libelleRole "
				+ "FROM role "
				+"WHERE role.idRole=utilisateur.idRole"
				+ "AND login = ? AND mdp = ?;");
			pst = connexion.prepareStatement(req);
			pst.setString(1, login);
			pst.setString(2, mdp);
			
			rs = pst.executeQuery();
			if(rs.next()) {
				rep = rs.getString(1);
			}
			rs.close();
			pst.close();
			
		}catch(SQLException erreurAffichage) {
			System.out.println("probleme lors de l'affichage ");
		}
		return rep;
		
	}
	
	
	//-----------RECHERCHER DU ROLE DE L'UTILISATEUR-------------------------
	public static int getIdRole(String login, String mdp) {
		String req = null;
		int rep = 0;
		try {
			req= ("SELECT  idRole "
				+ "FROM role "
				+"WHERE role.idRole=utilisateur.idRole"
				+ "AND login = ? AND mdp = ?;");
			pst = connexion.prepareStatement(req);
			pst.setString(1, login);
			pst.setString(2, mdp);
			
			rs = pst.executeQuery();
			if(rs.next()) {
				rep = rs.getInt(1);
			}
			rs.close();
			pst.close();
			
		}catch(SQLException erreurAffichage) {
			System.out.println("probleme lors de l'affichage ");
		}
		return rep;
		
	}
	
	
	/*
	 * 
	 *-------------------------Patie Taille -----------------------------
	 *
	 */
	
	
//Retourne toutes les tailles qui se trouve dans la bdd
	
	public static ArrayList<Taille> getTaille() {
		ArrayList <Taille> lesTailles = new ArrayList <Taille>();
		String req = null;
		String uneTaille = null;
		try {
			req =("SELECT * FROM taille;");
			rs = st.executeQuery(req);
			while(rs.next()) {
				uneTaille = rs.getString("laTaille");
				Taille laTailleV = new Taille(uneTaille);
				lesTailles.add(laTailleV);
			}
			rs.close();
		}catch(SQLException erreurAffichage) {
			 System.out.println("erreur d'affichage de la liste ");
		}
		
		for (Taille laTailleV : lesTailles) {
	        System.out.println("La taille = " + laTailleV.getLaTaille()+ ".");
	    }

		return lesTailles;
	
	}
=======

public class Modele {
	private static Connection connexion = null;
	private static Statement st = null;
	private static ResultSet rs = null;
	private static PreparedStatement pst = null;
	
	/*
	 * CONNEXION A LA BDD
	 */
	
	public static void connexion() { 
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			
			connexion = DriverManager.getConnection("jdbc:mysql://172.16.203.101/Fripouille?zeroDateTimeBehavior=CONVERT_TO_NULL&serverTimezone=UTC", "sio", "slam");
			// connexion = DriverManager.getConnection("jdbc:mysql://172.16.203.101/Fripouille?zeroDateTimeBehavior=CONVERT_TO_NULL&serverTimezone=UTC", "sio", "slam");
			// connexion = DriverManager.getConnection("jdbc:mysql://172.16.203.101/Fripouille?zeroDateTimeBehavior=CONVERT_TO_NULL&serverTimezone=UTC", "sio", "slam");
			st = connexion.createStatement(); //objet qui va nous permettre d'executé des requete

		}
	 
		catch(ClassNotFoundException erreur) {
			System.out.println("Le driver n'est pas chargé");
	
		}
		
		catch(SQLException erreurConnection) {
			System.out.println("Connexion ko ou erreur sql");
			erreurConnection.printStackTrace();
		}
	 }
	
	// RAJOUTER METHODE VERIFICATION CONNEXION BDD 
	
	/*
	 * 
	 *partie utilisateur 
	 *
	 */
	
	
	//-----------------CONNEXION DE L'UTLISATEUR-------------------- 
	public static boolean verifUser(String login, String mdp) {
		String req = null;
		Boolean rep = false;
		
		try {
			req="SELECT COUNT(*) FROM user WHERE login = ? AND mdp = ?;";
	        pst = connexion.prepareStatement(req);
	        pst.setString(1, login);
	        pst.setString(2, mdp);
	        
			rs = pst.executeQuery();
	        rs.next();
			if (rs.getInt(1) > 0) {
				//l'utlisateur existe et affichage de la page principale
				rep = true;
			}
			rs.close();
			pst.close();
		}
		catch(SQLException erreurAjout){
			System.out.println("Erreur lors de la connexion");
		}
		return rep;
	}
	
	public static String getLoginUser(String login, String mdp) {
		String req = null;
		String rep = null;
		try {
			req= ("SELECT  login FROM user WHERE login = ? AND mdp = ?;");
			pst = connexion.prepareStatement(req);
			pst.setString(1, login);
			pst.setString(2, mdp);
			
			rs = pst.executeQuery();
			if(rs.next()) {
				rep = rs.getString(1);
			}
			rs.close();
			pst.close();
			
		}catch(SQLException erreurAjout) {
			System.out.println("probleme lors de l'affichage ");
		}
		return rep;		
	}
	
	
	//-----------RECHERCHER DU ROLE DE L'UTILISATEUR-------------------------
	public static String getRole(String login, String mdp) {
		String req = null;
		String rep = null;
		
		try {
			req= ("SELECT  libelleRole "
				+ "FROM role "
				+ "WHERE role.idRole = utilisateur.idRole"
				+ "AND login = ? AND mdp = ?;");
			pst = connexion.prepareStatement(req);
			pst.setString(1, login);
			pst.setString(2, mdp);
			
			rs = pst.executeQuery();
			if(rs.next()) {
				rep = rs.getString(1);
			}
			rs.close();
			pst.close();
			
		}
		catch(SQLException erreurAjout) {
			System.out.println("probleme lors de l'affichage ");
		}
		return rep;
		
	}
	
	
>>>>>>> branch 'master' of https://github.com/weronikaska/Fripouilles.io


}
