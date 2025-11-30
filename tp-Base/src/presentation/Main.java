package presentation;

import entites.Employe;

public class Main {
    public static void main(String[] args) {
        Employe e1 = new Employe();
        Employe e2 = new Employe("faye", "Amy", 2000,4466);
        Employe e3 = new Employe("Diop", "Abib",3000,4400);
        e1.setNom("Sarr");
        e1.setPrenom("Seydina");
        e1.setNbHeuresW(2000);
        e1.setTjm(3000);
        System.out.println("Information Employe 1");
        System.out.println("Nom: " + e1.getNom());
        System.out.println("Prenom: " + e1.getPrenom());
        System.out.println("Salaire brut:" + e1.salaireBrut() + "fcfa");
        e2.setNom("Sam");
        e2.setPrenom("SModou");
        e2.setNbHeuresW(30000);
        e2.setTjm(600000);

        System.out.println("Information Employe 2");
        System.out.println("Nom: " + e2.getNom());
        System.out.println("Prenom: " + e2.getPrenom());
        System.out.println("Salaire brut:" + e2.salaireBrut() + "fcfa");
    }
}
