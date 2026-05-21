package legourmet;
//la classe plat represnetnt un plan de la carte avec 4 attributs prives
public class Plat {
private String nom; 
private String categorie;
private String prix;
private String vegetarien;
// constructeur prenant ces 4 attriuts 


public Plat (String nom, String categorie, String prix, String vegetarien) {
	this.nom=nom;
	this.categorie=categorie;
	this.prix=prix;
	this.vegetarien=vegetarien;
	
	// les accesseurs (getters, settteurs)
	
	
}


/**
 * @return the nom
 */
public String getNom() {
	return nom;
}


/**
 * @param nom the nom to set
 */
public void setNom(String nom) {
	this.nom = nom;
}


/**
 * @return the categorie
 */
public String getCategorie() {
	return categorie;
}


/**
 * @param categorie the categorie to set
 */
public void setCategorie(String categorie) {
	this.categorie = categorie;
}


/**
 * @return the prix
 */
public String getPrix() {
	return prix;
}


/**
 * @param prix the prix to set
 */
public void setPrix(String prix) {
	this.prix = prix;
}


/**
 * @return the vegetarien
 */
public String getVegetarien() {
	return vegetarien;
}


/**
 * @param vegetarien the vegetarien to set
 */
public void setVegetarien(String vegetarien) {
	this.vegetarien = vegetarien;
}
}
