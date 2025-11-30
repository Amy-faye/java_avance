package entites;

public class Employe {
    private String nom;
    private String prenom;
    private int nbHeuresW;
    private int tjm;

    public Employe(){}
    public Employe(String nom, String prenom,int nbHeuresW,int tjm) {
        this.nom = nom;
        this.prenom = prenom;
        this.nbHeuresW = nbHeuresW;
        this.tjm = tjm;
    }


    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public String getPrenom() {
        return prenom;
    }

    public void setPrenom(String prenom) {
        this.prenom = prenom;
    }

    public int getNbHeuresW() {
        return nbHeuresW;
    }

    public void setNbHeuresW(int nbHeuresW) {
        this.nbHeuresW = nbHeuresW;
    }

    public int getTjm() {
        return tjm;
    }

    public void setTjm(int tjm) {
        this.tjm = tjm;
    }
    public int salaireBrut(){
        return tjm*nbHeuresW;
    }
}
