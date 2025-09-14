package backend.academy.cli;

import com.beust.jcommander.JCommander;
import lombok.experimental.UtilityClass;
import lombok.extern.log4j.Log4j2;

@Log4j2
@UtilityClass
public class CliInput {

    public static CliParameters getCliParameters(String[] input) {

        CliParameters cliInput = new CliParameters();
        JCommander.newBuilder()
                .addObject(cliInput)
                .build()
                .parse(input);
        return cliInput;
    }
}
