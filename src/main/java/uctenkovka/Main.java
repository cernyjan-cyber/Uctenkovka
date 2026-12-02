package uctenkovka;

import java.io.IOException;
import java.nio.file.Path;

public class Main {
    public static void main(String[] args) throws IOException {
        Obchod obchod = Obchod.nacti(Path.of("obchod.json"));

        System.out.println(obchod.getNazev());
        System.out.println(obchod.getAdresa());
    }
}
