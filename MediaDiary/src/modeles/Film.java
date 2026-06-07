package modeles;
public class Film extends Media {

	public Film(String titre, int annee, float duree, String realisateur, String genre) {
		super(titre, annee,duree, realisateur, genre);
	}
	@Override
	public void display() {
		System.out.println(this);
	}

}