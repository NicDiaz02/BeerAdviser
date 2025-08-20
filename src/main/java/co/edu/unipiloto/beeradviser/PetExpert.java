package co.edu.unipiloto.beeradviser;

import java.util.ArrayList;
import java.util.List;

public class PetExpert {

    public List<String> getBreeds(String category) {
        List<String> breeds = new ArrayList<>();

        switch (category) {
            case "Pastores":
                breeds.add("Pastor catalán");
                breeds.add("Pastor alemán");
                breeds.add("Komondor");
                breeds.add("Pastor australiano");
                break;
            case "Pinscher":
                breeds.add("Dobermann");
                breeds.add("Pinscher alemán");
                breeds.add("Pinscher miniatura");
                breeds.add("Schnauzer");
                break;
            default:
                breeds.add("No hay razas para esta categoría");
                break;
        }
        return breeds;
    }
}
