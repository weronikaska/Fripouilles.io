package leModele;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;

// import des class metier
import classMetier.Catalogue;
import classMetier.Couleur;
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
			
			//connexion = DriverManager.getConnection("jdbc:mysql://172.16.203.101/Fripouille?zeroDateTimeBehavior=CONVERT_TO_NULL&serverTimezone=UTC", "sio", "slam");
			connexion = DriverManager.getConnection("jdbc:mysql://localhost/fripouilles?zeroDateTimeBehavior=CONVERT_TO_NULL&serverTimezone=UTC", "root", "");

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
	
	public static boolean estConnecte() {

        boolean rep = false;

        try {
            if (connexion != null && !connexion.isClosed()) {
                rep = true;
            }
        }
        catch (SQLException error) {
            error.printStackTrace();
        }

        return rep;

    }
	
	/*
	 * 
	 *----------------------Patie utilisateur ---------------------------------
	 *
	 */

	
	//-----------------CONNEXION DE L'UTLISATEUR-------------------- 
	public static boolean verifUser(String login, String mdp) {
		
		String req=null;
		Boolean rep = false;
		
		try {
			req="SELECT COUNT(*) FROM utilisateurs WHERE login = ? AND mdp = ?;";
	        pst = connexion.prepareStatement(req);
	        pst.setString(1, login);
	        pst.setString(2, mdp);
	        
			rs = pst.executeQuery();
	        rs.next();
	        
			if (rs.getInt(1) > 0) {
				rep = true; //l'utlisateur existe et affichage de la page principale
			}
			
			rs.close();
			pst.close();
			
		}
		catch(SQLException erreurVerifUser) {
			
			System.out.println("Erreur lors de la connexion");
		}
		
		return rep;
	}
	
	
	
	public static String getLoginUser(String login, String mdp) {
		
		String req = null;
		String rep = null;
		
		try {
			req= ("SELECT login FROM utilisateurs WHERE login = ? AND mdp = ?;");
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
		catch(SQLException erreurConnexionUser) {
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
	
	/*--------------------PARTIE COULEUR-------------------*/
	
	
	//-----------------Pour afficher la liste deroulante des couleurs  -------------------- 
	public static ArrayList<Couleur> getCouleur(){
		ArrayList<Couleur> lesCouleurs = new ArrayList <Couleur>();
		String req = null;
		String uneCouleur = null;
		try {
			rs = st.executeQuery(req);
			while(rs.next()) {
				uneCouleur = rs.getString("laCouleur");
				Couleur laCouleurV = new Couleur(uneCouleur);
				lesCouleurs.add(laCouleurV);
			}
			rs.close();
		}catch(SQLException erreurAffichage) {
			 System.out.println("erreur d'affichage de la liste ");
		}
		
		for (Couleur laCouleurV : lesCouleurs) {
	        System.out.println("La couleur = " + laCouleurV.getLaCouleur()+ ".");
	    }

		return lesCouleurs;
	
	}
	
	/*----------------------------PARTIE CATALOGUE-----------------*/
	
	
	//----------------affichage du catalogue--------------
	
	/*public static ArrayList<Catalogue> getCatalogue(){
		ArrayList<Catalogue> lesArticles = new ArrayList <Catalogue>();
		String req = null;
		String uneCouleur = null;
		try {
			rs = st.executeQuery(req);
			while(rs.next()) {
				uneCouleur = rs.getString("laCouleur");
				Couleur laCouleurV = new Couleur(uneCouleur);
				lesCouleurs.add(laCouleurV);
			}
			rs.close();
		}catch(SQLException erreurAffichage) {
			 System.out.println("erreur d'affichage de la liste ");
		}
		
		for (Couleur laCouleurV : lesCouleurs) {
	        System.out.println("La couleur = " + laCouleurV.getLaCouleur()+ ".");
	    }

		return lesCouleurs;
	}*/
}
