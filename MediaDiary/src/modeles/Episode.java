package modeles;
public class Episode extends Media {

	Serie serie;
	private int numSaison;
	private int numEpisode;

	public Episode (Serie serie, int numSaison, int numEpisode,String titre, int annee, float duree, String realisateur, String genre) {
		super(titre, annee, duree, realisateur, genre);
		this.serie = serie;
		this.numSaison = numSaison;
	}
	@Override
	public void display() {
		System.out.println(this);
		System.out.println("serie numéro: "+numEpisode+"saison numéro: "+numSaison);
		System.out.println(serie);
	}

}