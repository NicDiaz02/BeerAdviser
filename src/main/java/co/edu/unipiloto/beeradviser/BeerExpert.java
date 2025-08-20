package co.edu.unipiloto.beeradviser;

import java.util.ArrayList;
import java.util.List;

public class BeerExpert {

    public List<String> getBrands(String color) {
        List<String> brands = new ArrayList<>();

        switch (color) {
            case "light":
                brands.add("Jail Pale Ale");
                brands.add("Gout Stout");
                break;
            case "amber":
                brands.add("Red Moose");
                brands.add("Amber Bock");
                break;
            case "brown":
                brands.add("Brown Bear Beer");
                brands.add("Nut Brown Ale");
                break;
            case "dark":
                brands.add("Dark Lager");
                brands.add("Guinness");
                break;
            default:
                brands.add("No recommendations");
                break;
        }
        return brands;
    }
}
