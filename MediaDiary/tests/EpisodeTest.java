import diary.Episode;
import diary.Serie;
public class EpisodeTest {
	static boolean res=false;
	public static void main(String[] args) {
        testConstructor();
        testEpisodeInheritance();
        if(res)
        	System.out.println("All tests passed for episode");
        else
        	System.out.println("ERROR");
    }
	private static void testEpisodeInheritance() {
        Serie s = new Serie(10, "Friends", 1994, 22.0f, "Crane", "Comedy");
        Episode e = new Episode(s, 1, 5, "The One with the Laundry", 1994, 22.0f, "Casper", "Comedy");
        
        assert e.getTitre().equals("The One with the Laundry") : "Title inheritance failed.";
        assert e.getAnnee() == 1994 : "Year inheritance failed.";
        System.out.println("- testEpisodeInheritance passed.");
    }
	private static void testConstructor() {
		Serie s=new Serie(10,"RuQingYun",2025, 22.0f, "XXXXXX", "Comedy");
		if(s!=null)
			res=true;
	}
	
}

    
    
