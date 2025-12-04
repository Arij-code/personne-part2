public class Personne {
private String nom;
private String prenom;
private int anneeNaissance;
private String etatCivil;
private String sexe; 
private Personne conjoint;
private Personne pere;
private Personne mere;
public Personne(String nom, String prenom, int anneeNaissance, String etatCivil, String sexe,Personne pere,
Personne mere) {
this.nom = nom;
this.prenom = prenom;
this.anneeNaissance = anneeNaissance;
this.etatCivil = etatCivil;
this.sexe = sexe.toUpperCase();
this.conjoint = null;
this.pere = pere;
this.mere = mere;
System.out.println("Nouvelle personne construite.");
}
public int age(int anneeCourante) {
return anneeCourante - anneeNaissance;
}
public void marier(Personne p) {
if (this.conjoint != null || p.conjoint != null) {
System.out.println("Erreur : l'une des personnes est déjà mariée !");
return;
}
this.conjoint = p;
p.conjoint = this;
this.etatCivil = "marié(e)";
p.etatCivil = "marié(e)";
System.out.println(this.prenom + " " + this.nom + " et " + p.prenom + " " + p.nom + " se sont mariés !");
}
public String afficheInfos() {
String info="";
if (this.etatCivil.equals("marié(e)") && this.conjoint != null) {
if (this.sexe.equals("F")) {

info = "Mme " + conjoint.nom + " née " + this.nom + " " + this.prenom +
" est née en " + anneeNaissance + ", elle est " + etatCivil + ".";
} else if (this.sexe.equals("H")) {

info = "M. " + this.nom + " " + this.prenom +
" est né en " + anneeNaissance + ", il est " + etatCivil + ".";
}
} else {
if (this.sexe.equals("F")){
info = "Mlle " ;
} else if (this.sexe.equals("H")){
info = "M. " ;
}
info += this.nom + " " + this.prenom +
" est né(e) en " + anneeNaissance + ", il/elle est " + etatCivil + ".";

if (this.pere != null) {
info += " Père: " + this.pere.nom + " " + this.pere.prenom + ".";
}

if (this.mere != null) {
info += " Mère: " + this.mere.nom + " " + this.mere.prenom + ".";
} }
return info;
}
public static void main(String[] args) {
Personne jean = new Personne("Dupont", "Jean", 1970, "marié", "H",null,null);
Personne anne = new Personne("Martin", "Anne", 1972, "marié", "F",null,null);
jean.marier(anne);
Personne pierre = new Personne("Dupont", "Pierre", 2000, "célibataire", "H", jean, anne);

System.out.println(jean.afficheInfos());
System.out.println(anne.afficheInfos());
System.out.println(pierre.afficheInfos());
}