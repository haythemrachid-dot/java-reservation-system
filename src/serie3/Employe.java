package serie3;

public class Employe {
	private String nom;
	private String grade;
	private float salaire;
	private Service service;

	public Employe(String nom, String grade, float salaire) {
		this.nom = nom;
		this.grade = grade;
		this.salaire = salaire;
		this.service = null;
	}

	public String getNom() {
		return nom;
	}

	public void setGrade(String grade) {
		this.grade = grade;
	}

	public String getGrade() {
		return grade;
	}

	public void setService(Service service) {
		this.service = service;
	}

	public Service getService() {
		return service;
	}

	public void setSalaire(float salaire) {
		this.salaire = salaire;
	}

	public float getSalaire() {
		return salaire;
	}

	public String toString() {
		return "Employe [nom=" + nom + ", grade=" + grade + ", salaire=" + salaire + "]";
	}
}