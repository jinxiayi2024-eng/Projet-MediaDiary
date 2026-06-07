package modeles;
import java.util.*;
import java.io.Serializable;

public class ListeMedia implements Serializable {

    private static final long serialVersionUID = 1L;

    Utilisateur utilisateur;
    private String nom;
    ArrayList<Media> medias;

    public ListeMedia(String nom) {
        this.nom = nom;
        medias = new ArrayList<Media>();
    }

    public ListeMedia(String nom, Utilisateur u) {
        this.nom = nom;
        medias = new ArrayList<Media>();
        this.utilisateur = u;
    }

    public void addMedia(Media m) {    
        if (!existMedia(m)) {
            medias.add(m);
        }
    }

    public void supprimeMedia(Media m) {
        int n = medias.indexOf(m);
        if (n < 0 || n >= medias.size()) {
            System.out.println("Indice invalide");
            return;
        }
        medias.remove(n);
    }

    public void display() {
        System.out.println(nom + ":" + medias);
    }

    public boolean existMedia(Media m) {
        return medias.contains(m);
    }

    public ArrayList<Media> getMedias() {
        return medias;
    }

    public int getNombreMedias() {
        return medias.size();
    }

    public String getNom() {
        return nom;
    }
    
    @Override
    public String toString() {
        if (medias.isEmpty()) {
            return "aucun média";
        }

        String s = "";
        for (Media m : medias) {
            s += m.getTitre() + ", ";
        }

        return s;
    }
}