import diary.Utilisateur;
import diary.Media;
public class UtilisateurTest {

	public static void main(String[] args) {
		testFollowUser();
		testAddNoteWatchesMedia();
		System.out.println("UtilisateurTest: All tests passed.");
	}

	private static void testFollowUser() {
		Utilisateur u1 = new Utilisateur("Alice");
		Utilisateur u2 = new Utilisateur("Bob");
		u1.suitePerso(u2);

		assert u1.toString().contains("Bob") : "User Alice should be following Bob.";
		System.out.println("- testFollowUser passed.");
	}

	private static void testAddNoteWatchesMedia() {
		Utilisateur u = new Utilisateur("Alice");
		Media m = new Media("Titanic", 1997, 195.0f, "Cameron", "Drama");

		u.addnote(m, 10);
		// addnote triggers voirMedia, so it should appear in the toString
		assert u.toString().contains("Titanic") : "Media should be marked as seen after adding a note.";
		System.out.println("- testAddNoteWatchesMedia passed.");
	}

}
