package modeles;
import java.util.*;
public class FactoryMedia {
	
	/**
	 * @author  JiayaoLI
	 */

	public FactoryMedia() {
	}

	public static ArrayList<Media> createMediaListe() {
		ArrayList<Media> medias=new ArrayList<Media>();

		Serie friends = new Serie(236,"Friends",1994,22,"David Crane / Marta Kauffman","Comedy");
		friends.addScore(4.85);
		medias.add(friends);

		Film titanic = new Film("Titanic",1997,195,"James Cameron","Romance");
		titanic.addScore(4.75);
		medias.add(titanic);
		
		Serie ruQingYun = new Serie(36,"RuQingYun",2025,45,"Production chinoise","Romance");
		ruQingYun.addScore(3.50);
		medias.add(ruQingYun);
		
		Serie hikaru = new Serie(75,"Hikaru no Go",2001,23,"Studio Pierrot","Anime");
		hikaru.addScore(4.65);
		hikaru.addAvis("Très bonne série autour du jeu de go.");
		hikaru.addAvis("Les personnages évoluent beaucoup au fil de l'histoire.");
		medias.add(hikaru);
		
		Serie alice = new Serie(16,"Alice in Borderland",2020,50,"Shinsuke Sato","Thriller");
		alice.addScore(4);
		alice.addAvis("Une série intense avec beaucoup de suspense.");
		alice.addAvis("Les jeux sont bien construits.");
		medias.add(alice);
		
	    Serie cupcake = new Serie(5,"Old Fashion Cupcake",2022,25,"Kato Ayaka","Romance");
	    cupcake.addScore(4.4);
	    cupcake.addAvis("Une ambiance calme et mature.");
	    medias.add(cupcake);
	    
	    Serie deathNote = new Serie(37,"Death Note",2006,23,"Tetsuro Araki","Anime");
	    deathNote.addScore(4.5);
	    deathNote.addAvis("Une série très prenante avec une forte tension.");
	    medias.add(deathNote);
	    
	    
	    Film forrestGump = new Film("Forrest Gump",1994,142,"Robert Zemeckis","Comedy");
	    forrestGump.addScore(4.75);
	    forrestGump.addAvis("Un film classique avec un personnage très marquant.");
	    medias.add(forrestGump);

	    Film theMatrix = new Film("The Matrix",1999,136,"Lana Wachowski / Lilly Wachowski","Science-fiction");
	    theMatrix.addScore(4.55);
	    theMatrix.addAvis("Un film de science-fiction très connu avec une forte identité visuelle.");
	    medias.add(theMatrix);
		
		return medias;
	}

	public static ArrayList<Utilisateur> createUtilisateur() {
		ArrayList<Utilisateur> utilisateurs=new ArrayList<Utilisateur>();
		Utilisateur u0=new Utilisateur("Jisung");
		Utilisateur u1=new Utilisateur("Minghao");
		Utilisateur u2=new Utilisateur("Doufu");
		Utilisateur u3=new Utilisateur("Yaochi");
		Utilisateur u4=new Utilisateur("Ssjjj");
		
		utilisateurs.add(u0);
		utilisateurs.add(u1);
		utilisateurs.add(u2);
		utilisateurs.add(u3);
		utilisateurs.add(u4);
		
		return utilisateurs;
	}
}

