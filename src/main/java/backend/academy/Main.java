package backend.academy;

import backend.academy.services.LogService;
import java.io.IOException;
import java.net.URISyntaxException;
import lombok.experimental.UtilityClass;
import lombok.extern.slf4j.Slf4j;


@Slf4j
@UtilityClass
public class Main {
    public static void main(String[] args) throws IOException, URISyntaxException {

        LogService logService = new LogService(args);
        logService.run();
    }
}


