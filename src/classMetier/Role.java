package classMetier;

public class Role {
	private int idRole;
	private String libelleRole;
	
	public Role(int unIdRole, String unLibelle) {
		this.idRole = unIdRole;
		this.libelleRole = unLibelle;
	}

	public int getIdRole() {
		return this.idRole;
	}

	public void setIdRole(int unIdRole) {
		this.idRole = unIdRole;
	}

	public String getLibelleRole() {
		return this.libelleRole;
	}

	public void setLibelleRole(String unLibelle) {
		this.libelleRole = unLibelle;
	}
	
	public String toString() {
		return "id du role: "+this.idRole+", le role:"+this.libelleRole;
	}
}
