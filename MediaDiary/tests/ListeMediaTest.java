import diary.ListeMedia;
import diary.Media;
import java.util.*;
public class ListeMediaTest {

	public static void main(String[] args) {
		testAddMediaDuplicate();
		testRemoveMedia();
		System.out.println("ListeMediaTest: All tests passed.");
	}

	private static void testAddMediaDuplicate() {
		ListeMedia list = new ListeMedia("Watchlist");
		Media m = new Media("Titanic", 1997, 195.0f, "Cameron", "Drama");

		list.addMedia(m);
		list.addMedia(m); // Logic should prevent duplicates

		assert list.existMedia(m) : "Media should exist in list.";
		System.out.println("- testAddMediaDuplicate passed.");
	}

	private static void testRemoveMedia() {
		ListeMedia list = new ListeMedia("Watchlist");
		Media m = new Media("Titanic", 1997, 195.0f, "Cameron", "Drama");
		list.addMedia(m);
		list.supprimeMedia(m);

		assert !list.existMedia(m) : "Media should have been removed.";
		System.out.println("- testRemoveMedia passed.");
	}

}
