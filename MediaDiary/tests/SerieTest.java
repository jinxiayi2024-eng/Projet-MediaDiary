import diary.Serie;
import diary.Episode;
public class SerieTest {
	    public static void main(String[] args) {
	        testAddEpisodeIncrementsCount();
	        System.out.println("SerieTest: All tests passed.");
	    }

	    private static void testAddEpisodeIncrementsCount() {
	        Serie s = new Serie(0, "Breaking Bad", 2008, 45.0f, "Vince Gilligan", "Drama");
	        Episode e = new Episode(s, 1, 1, "Pilot", 2008, 58.0f, "Vince Gilligan", "Drama");
	        
	        s.addEpisode(e);
	        // Checking if nbEpisode incremented from 0 to 1
	        assert s.toString().contains("1") : "Episode count did not increment in the toString output.";
	        System.out.println("- testAddEpisodeIncrementsCount passed.");
	    }
}

