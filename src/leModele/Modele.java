package leModele;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class Modele {
	private static Connection connexion = null;
	private static Statement st = null;
	private static ResultSet  rs = null;
	private static PreparedStatement pst = null;
	
	/*
	 * CONNEXION A LA BDD
	 */
	
	public static void connexion() { 
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			
			connexion = DriverManager.getConnection("jdbc:mysql://172.16.203.102/Fripouille?zeroDateTimeBehavior=CONVERT_TO_NULL&serverTimezone=UTC", "sio", "slam");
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
	 *patie utlisateur 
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
		}catch(SQLException erreurAjout){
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
			
		}catch(SQLException erreurAjout) {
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
			
		}catch(SQLException erreurAjout) {
			System.out.println("probleme lors de l'affichage ");
		}
		return rep;
		
	}


}
