import diary.Film;

public class FilmTest {
	public static void main(String[] args) {
		Film f = new Film("Titanic", 1997, 195.0f, "James Cameron", "Drama");

		// Test 1: Inheritance of data
		assert f.getTitre().equals("Titanic") : "FAIL: Title not stored correctly.";
		assert f.getAnnee() == 1997 : "FAIL: Year not stored correctly.";
		System.out.println("Test Metadata: PASSED");

		// Test 2: Inheritance of scoring logic (Binary check on calculation)
		f.addScore(10);
		f.addScore(20);
		// Note: sum(30)/count(2) = 15.0
		assert f.getAverageScore() == 15.0 : "FAIL: Average score should be 15.0. Found: " + f.getAverageScore();
		System.out.println("Test Scoring Logic: PASSED");

		System.out.println("Film: All binary tests passed.");
	}
}
