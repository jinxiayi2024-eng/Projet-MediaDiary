import diary.ListeSuit;
import diary.Utilisateur;
import java.util.*;
public class ListeSuitTest {
	public static void main(String[] args) {
        Utilisateur me = new Utilisateur("Me");
        Utilisateur target = new Utilisateur("Target");
        ListeSuit list = new ListeSuit(me);

        // Test 1: Addition logic
        list.addPerso(target);
        assert list.existPerso(target) == true : "FAIL: Target should exist in the list after addPerso.";
        System.out.println("Test Addition: PASSED");

        // Test 2: Removal logic
        list.supprimePerso(target);
        assert list.existPerso(target) == false : "FAIL: Target should not exist after supprimePerso.";
        System.out.println("Test Removal: PASSED");

        System.out.println("ListeSuit: All binary tests passed.");
    }
}

