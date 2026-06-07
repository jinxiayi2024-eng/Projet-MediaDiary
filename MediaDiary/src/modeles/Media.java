package modeles;
import java.util.*;
import java.io.Serializable;

public abstract class Media implements Notable, Serializable {

    private static final long serialVersionUID = 1L;


	ArrayList<ListeMedia> listeMedia;

	private String titre;
	private int annee;
	private float duree;
	private String realisateur;
	private String genre;
	private ArrayList<Double> scores;
	private ArrayList<String> avis;
	
	
	public Media(String titre, int annee, float duree, String realisateur, String genre){
		this.titre = titre;
		this.annee = annee;
		this.duree = duree;
		this.realisateur = realisateur;
		this.genre = genre;
		scores=new ArrayList <Double>();
		avis=new ArrayList <String>();
		
	} 
	
	// Méthode retournant une chaîne de caractères décrivant la valeur des attributs de cet objet
	public String toString () {
		String s="";
	    s+="media title: "+titre+"\n annee: "+annee+" duree: "+duree+" realisateur: "+realisateur+" genre: "+genre+" score moyen: "+this.getAverageScore() ; 
	    s+="Avis :";
        if (getAvis().isEmpty()) {
          s+="Aucun avis";
        } 
        else {
            for (String a : getAvis()) {
                s+="- " + a;
            }
        }
      return (s+"\n") ;
	
	}

	public abstract void display();
	
	public void addScore(double score) {
        scores.add(score);
    }
	
	public double getAverageScore() {
        if(scores.isEmpty()) return 0;
        
        double sum = 0;
        for(double s : scores){
            sum += s;
        }
        return sum / scores.size();
    }
	
	
	public void addAvis(String avis) {
        this.avis.add(avis);
    }

    public ArrayList<String> getAvis() {
    	return avis;
    }


	public String getTitre() {
		return titre;
	}


	public void setTitre(String titre) {
		this.titre = titre;
	}


	public int getAnnee() {
		return annee;
	}


	public void setAnnee(int annee) {
		this.annee = annee;
	}


	public float getDuree() {
		return duree;
	}


	public void setDuree(float duree) {
		this.duree = duree;
	}


	public String getRealisateur() {
		return realisateur;
	}


	public void setRealisateur(String realisateur) {
		this.realisateur = realisateur;
	}


	public String getGenre() {
		return genre;
	}
	

	public void setGenre(String genre) {
		this.genre = genre;
	}


	public ArrayList<Double> getScores() {
		return scores;
	}


	public void setScores(ArrayList<Double> scores) {
		this.scores = scores;
	}

	/**
	 * @author tianyihua
	 */
}