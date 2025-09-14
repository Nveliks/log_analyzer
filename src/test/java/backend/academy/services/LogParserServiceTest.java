package backend.academy.services;

import backend.academy.exceptions.WrongLogArgument;
import backend.academy.utilities.Log;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.ZonedDateTime;

class LogParserServiceTest {


    @Test
    void shouldParseLog() {
        Log log = LogParserService.parseLogWithPattern("93.180.71.3 - - [17/May/2024:08:05:27 +0000]" +
                " \"GET /downloads/product_1 HTTP/1.1\" 304 0 \"-\" \"Debian APT-HTTP/1.3 (0.8.16~exp12ubuntu10.21)\"");
        Assertions.assertNotEquals(null, log);
        Assertions.assertEquals("93.180.71.3", log.address());
        Assertions.assertEquals(ZonedDateTime.of(LocalDateTime.of(2024, 5, 17, 8, 5, 27), ZoneId.of("Z")), log.time());
    }

    @Test
    void shouldThrowWrongLogArgument() {
        String logMessage = " [17/May/2024:08:05:27 +0000]" +
                " \"GET /downloads/product_1 HTTP/1.1\" 304 0 \"-\" \"Debian APT-HTTP/1.3 (0.8.16~exp12ubuntu10.21)\"";

        Assertions.assertThrowsExactly(WrongLogArgument.class, () -> LogParserService.parseLogWithPattern(logMessage));
    }

}