import diary.FactoryMedia;
import diary.ListeMedia;
import diary.Utilisateur;
import diary.Media;
import diary.Serie;
import java.util.*;
public class FactoryMediaTest {
	private boolean res = false;

	public static void main(String[] args) {
		testCreateMediaListe();
		testCreateUtilisateur();
		System.out.println("FactoryMediaTest: All binary tests passed.");
	}

	private static void testCreateMediaListe() {
		ArrayList<Media> medias = FactoryMedia.createMediaListe();

		// Binary Test 1: Is the list null or empty?
		assert medias != null : "FAIL: Media list should not be null.";
		assert !medias.isEmpty() : "FAIL: Media list should not be empty.";

		// Binary Test 2: Are the specific expected items present?
		// (Checking the 4th item which should be the Serie 'RuQingYun')
		assert medias.get(3) instanceof Serie : "FAIL: Item at index 3 should be an instance of Serie.";
		assert medias.get(3).getTitre().equals("RuQingYun") : "FAIL: Serie title mismatch.";

		System.out.println("testCreateMediaListe: PASSED");
	}

	private static void testCreateUtilisateur() {
		ArrayList<Utilisateur> users = FactoryMedia.createUtilisateur();

		// Binary Test 3: Check list size
		// Based on your code, you added u0, u1, u2, u3, u4 (5 users)
		assert users.size() == 5 : "FAIL: Expected 5 users, found " + users.size();

		// Binary Test 4: Check specific user content
		assert users.get(0).toString().contains("Jisung") : "FAIL: First user should be Jisung.";

		System.out.println("testCreateUtilisateur: PASSED");
	}

}
