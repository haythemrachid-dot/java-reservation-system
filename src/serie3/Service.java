package serie3;

import java.util.Vector;

public class Service {
	private String nom;
	private int numTel;
	private Employe chef;
	private Vector<Employe> employes;

	public Service(String nom, int numTel) {
		this.nom = nom;
		this.numTel = numTel;
		this.chef = null;
		this.employes = new Vector<Employe>();
	}

	public String getNom() {
		return nom;
	}

	public int getNombreEmploye() {
		return employes.size();
	}

	public void setNumTel(int numTel) {
		this.numTel = numTel;
	}

	public int getNumTel() {
		return numTel;
	}

	public Employe getChef() {
		return chef;
	}

	public void setChef(Employe chef) {
		this.chef = chef;
	}

	public void affecterEmploye(Employe e) {
		if (e == null) {
			return;
		}
		if (!employes.contains(e)) {
			employes.add(e);
		}
		e.setService(this);
	}

	public void eliminerEmploye(Employe e) {
		if (e == null) {
			return;
		}
		if (employes.remove(e) && e.getService() == this) {
			e.setService(null);
		}
	}

	public String toString() {
		String nomChef = (chef != null) ? chef.getNom() : "Aucun";
		String listeEmp = "";

		for (int i = 0; i < employes.size(); i++) {
			Employe emp = employes.get(i);
			if (emp != null) {
				if (chef == null || !emp.getNom().equals(chef.getNom())) {
					if (!listeEmp.isEmpty()) {
						listeEmp += ", ";
					}
					listeEmp += emp.getNom();
				}
			}
		}

		if (listeEmp.isEmpty()) {
			listeEmp = "Aucun";
		}

		return "Service [nom=" + nom + ", numTel=" + numTel + ", chef=" + nomChef + ", employes=" + listeEmp + "]";
	}
}