package backend.academy.services;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import java.io.IOException;
import java.nio.file.Path;
import java.nio.file.Paths;

class ProcessingServiceTest {


    @Test
    void shouldGetAPath() throws IOException {
        Path path = ProcessingService.checkPath("/src/resources/LocalText1.txt");
        Assertions.assertEquals(Paths.get("/src/resources/LocalText1.txt"), path);
    }
}