package modeles;
import java.util.ArrayList;
import java.io.Serializable;

public class ListeSuit implements Serializable {

    private static final long serialVersionUID = 1L;

    Utilisateur utilisateur;
    private ArrayList<Utilisateur> peros;

    public ListeSuit(Utilisateur u) {
        utilisateur = u;
        peros = new ArrayList<Utilisateur>();
    }

    public void supprimePerso(Utilisateur pero) {
        int n = peros.indexOf(pero);
        if (n < 0 || n >= peros.size()) {
            System.out.println("Indice invalide");
            return;
        }
        peros.remove(n);
    }

    public boolean existPerso(Utilisateur pero) {
        return peros.contains(pero);
    }

    public void display() {
        System.out.print(utilisateur.getPseudo() + " : " + this);
    }

    public void addPerso(Utilisateur u) {
        if (!existPerso(u)) {
            peros.add(u);
        }
    }

    public ArrayList<Utilisateur> getPersonnesSuivies() {
        return peros;
    }

    public int getNombrePersonnesSuivies() {
        return peros.size();
    }

    @Override
    public String toString() {
        if (peros.isEmpty()) {
            return "aucun utilisateur";
        }

        String s = "";
        for (Utilisateur u : peros) {
            s += u.getPseudo() + ", ";
        }

        return s;
    }
}