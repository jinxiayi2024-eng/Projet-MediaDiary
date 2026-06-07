package modeles;
import java.util.*;
import java.io.Serializable;

public class Utilisateur implements Serializable {

    private static final long serialVersionUID = 1L;

    private String pseudo;
    private ListeMedia mediaVus;
    private ListeSuit persoSuit;
    private ArrayList<ListeMedia> listes;

    public Utilisateur(String pseudo) {
        this.pseudo = pseudo;
        listes = new ArrayList<ListeMedia>();
        persoSuit = new ListeSuit(this);
        mediaVus = new ListeMedia("mediaVus");
    }

    public void voirMedia(Media m) {
        mediaVus.addMedia(m);
    }

    public void suitePerso(Utilisateur u) {
        persoSuit.addPerso(u);
    }

    public void supprimePerso(Utilisateur u) {
        persoSuit.supprimePerso(u);
    }

    public void addnote(Media m1, double score) {
        voirMedia(m1);
        m1.addScore(score);
    }

    public void addavis(Media m, String s) {
        voirMedia(m);
        m.addAvis(s);
    }

    public String getPseudo() {
        return pseudo;
    }

    public ListeMedia getMediaVus() {
        return mediaVus;
    }

    public ListeSuit getPersoSuit() {
        return persoSuit;
    }

    public ArrayList<ListeMedia> getListes() {
        return listes;
    }
    
    public void ajouterListe(ListeMedia liste) {
        listes.add(liste);
    }

    public ListeMedia getListe(int index) {
        return listes.get(index);
    }

    @Override
    public String toString() {
        return pseudo;
    }

    public String getProfilTexte() {
        String s = "";
        s += "Pseudo : " + pseudo + "\n";
        s += "Médias déjà vus : " + mediaVus + "\n";
        s += "Utilisateurs suivis : " + persoSuit + "\n";

        if (!listes.isEmpty()) {
            s += "Autres listes : " + listes + "\n";
        }

        return s;
    }

    public void display() {
        System.out.println("pseudo de user: " + pseudo);
    }
}