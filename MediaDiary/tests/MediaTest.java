import diary.Media;
public class MediaTest {
	private static void testAverageScore() {
        Media m = new Media("Inception", 2010, 148.0f, "Nolan", "Sci-Fi");
        m.addScore(10);
        m.addScore(20);
        // Note: Due to integer division in the original code, this may return 15.0
        assert(15.0==m.getAverageScore());
        System.out.println("Test for average score pass");
    }
    private static void testAddAvis() {
        Media m = new Media("Inception", 2010, 148.0f, "Nolan", "Sci-Fi");
        m.addAvis("Great movie!");
        assert(m.getAvis().contains("Great movie!"));
        System.out.println("Test for add avis pass");
    }

    public static void main(String[] args) {
    	testAverageScore();
    	testAddAvis();
        System.out.println("Media: ALL Test passed.");
    }
}