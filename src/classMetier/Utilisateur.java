package classMetier;

public class Utilisateur {
	
	private int idUser;
	private String login;
	private String mdp;
	private String nom;
	private String prenom;
	private int telephone;
	private String mail;
	private Role unRole;
	
	public Utilisateur(int unIdUser, String leLogin, String leMdp) {
		this.idUser = unIdUser;
		this.login = leLogin;
		this.mdp = leMdp;
	}
	
	
	public Utilisateur(int unIdUser, String leLogin, String leMdp,String unNom, String unPrenom, int unTelephone , String unMail, Role leRole) {
		this.idUser = unIdUser;
		this.login = leLogin;
		this.mdp = leMdp;
		this.nom = unNom;
		this.prenom = unPrenom;
		this.telephone = unTelephone;
		this.unRole = leRole;
	}


	public int getIdUser() {
		return this.idUser;
	}


	public void setIdUser(int unIdUser) {
		this.idUser = unIdUser;
	}


	public String getLogin() {
		return this.login;
	}


	public void setLogin(String unLogin) {
		this.login = unLogin;
	}


	public String getMdp() {
		return this.mdp;
	}


	public void setMdp(String unMdp) {
		this.mdp = unMdp;
	}


	public String getNom() {
		return this.nom;
	}


	public void setNom(String unNom) {
		this.nom = unNom;
	}


	public String getPrenom() {
		return this.prenom;
	}


	public void setPrenom(String unPrenom) {
		this.prenom = unPrenom;
	}


	public int getTelephone() {
		return this.telephone;
	}


	public void setTelephone(int unTelephone) {
		this.telephone = unTelephone;
	}


	public String getMail() {
		return this.mail;
	}


	public void setMail(String unMail) {
		this.mail = unMail;
	}


	public Role getUnRole() {
		return this.unRole;
	}


	public void setUnRole(Role unRole) {
		this.unRole = unRole;
	}
	
	public String toString() {
		return "l'Utlisateur: identifiant= "+this.idUser+ ", login= "+this.login+", nom= "+this.nom+ ", prenom= "+this.prenom+ ", telephone= "+this.telephone+", mail= "+this.mail+", le role= "+this.unRole;
	}
	
	
	

}
