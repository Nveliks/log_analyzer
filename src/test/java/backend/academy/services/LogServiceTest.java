package backend.academy.services;

import backend.academy.formats.Utility;
import org.junit.jupiter.api.Test;
import java.io.IOException;
import java.net.URISyntaxException;
import java.nio.file.Paths;
import static org.junit.jupiter.api.Assertions.*;

class LogServiceTest {

    @Test
    void run() throws IOException, URISyntaxException {
        LogService logService = new LogService(new String[]{"--path",
                "src/test/java/backend/academy/resources/Resources2/*.txt", "--from", "2024-01-01",
                "--to", "2024-05-17", "--format", "adoc", "--filter-field", "address", "--filter-value", "14.14.14.14"});
        logService.run();
        assertEquals(-1L, Utility.filesCompareByLine(Paths.get("src/result/report.adoc"),
                Paths.get("src/test/java/backend/academy/resources/LogServiceFiltred.txt")));
    }
}