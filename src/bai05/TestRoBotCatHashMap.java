package bai05;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class TestRoBotCatHashMap {

    public static void main(String[] args) {
        Map<String, RoBotCat> robotCatList = new HashMap<>();
        robotCatList.put("MeoMeo", new RoBotCat("Meomeo"));

        Map<String, List<SubNav>> nav = new HashMap<>();

        List<SubNav> recipeSubNav = new ArrayList<>();
        SubNav subNavRecipe01 = new SubNav();
        SubNav subNavRecipe02 = new SubNav();
        recipeSubNav.add(subNavRecipe01);
        recipeSubNav.add(subNavRecipe02);

        List<SubNav> inTheKitChenSubNav = new ArrayList<>();
        SubNav inTheKitChenSubNav1 = new SubNav();
        SubNav inTheKitChenSubNav2 = new SubNav();
        inTheKitChenSubNav.add(inTheKitChenSubNav1);
        inTheKitChenSubNav.add(inTheKitChenSubNav2);

        nav.put("RECIPE", recipeSubNav);
        nav.put("IN THE KICTCHEN", inTheKitChenSubNav);


    }
}
