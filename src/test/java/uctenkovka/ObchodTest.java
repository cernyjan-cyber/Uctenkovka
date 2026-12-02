package uctenkovka;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class ObchodTest {
    @TempDir
    Path slozka;


    void nacteNazevAAdresu() throws IOException {
        Path soubor = slozka.resolve("obchod.json");
        Files.writeString(soubor, """
                {"adresa": "Brno", "nazev": "U Lípy"}
                """);

        Obchod obchod = Obchod.nacti(soubor);

        assertEquals("U Lípy", obchod.getNazev());
        assertEquals("Brno", obchod.getAdresa());
    }

    @Test
    void odmitneChybejiciAdresu() throws IOException {
        Path soubor = slozka.resolve("obchod.json");
        Files.writeString(soubor, "{\"nazev\": \"U Lípy\"}");

        assertThrows(IOException.class, () -> Obchod.nacti(soubor));
    }
}
