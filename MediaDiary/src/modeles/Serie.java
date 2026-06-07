package modeles;
import java.util.*;

public class Serie extends Media {

	private int nbEpisode;
	private ArrayList<Episode> episodes;

	public Serie(int nbEpisode,String titre, int annee, float duree, String realisateur, String genre) {
		super(titre,  annee,  duree, realisateur, genre);
		this.nbEpisode = nbEpisode;
		episodes=new ArrayList<Episode>();
	}
	public String toString() {
	    return (super.toString() + " nombre d'episodes: " + nbEpisode);
	}
	@Override
	public void display() {
		System.out.println(this);
	}
	
	public void addEpisode(Episode e) {
	    episodes.add(e);
	    nbEpisode+=1;
	}


}