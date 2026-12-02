package uctenkovka;

import com.google.gson.Gson;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class Obchod {
    private final String nazev;
    private final String adresa;

    public Obchod(String nazev, String adresa) {
        this.nazev = nazev;
        this.adresa = adresa;
    }

    public static Obchod nacti(Path soubor) throws IOException {
        String json = Files.readString(soubor);
        Gson gson = new Gson();
        return gson.fromJson(json, Obchod.class);
    }

    public String getNazev() {
        return nazev;
    }

    public String getAdresa() {
        return adresa;
    }

}
