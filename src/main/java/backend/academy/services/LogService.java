package backend.academy.services;

import backend.academy.cli.CliInput;
import backend.academy.connections.Connection;
import backend.academy.exceptions.WrongLogArgument;
import backend.academy.exceptions.WrongParametersArgument;
import backend.academy.utilities.HttpResponseMapper;
import backend.academy.utilities.Parameters;
import java.io.IOException;
import java.net.URISyntaxException;
import java.nio.file.Path;
import lombok.Getter;
import lombok.extern.log4j.Log4j2;

@Log4j2
@Getter

public class LogService {
    private final String[] args;
    private Parameters parameters;
    private Connection connection;
    private AnalyzerService analyzerService;

    public LogService(String[] args) {
        this.args = args;
    }

    public void run() throws IOException, URISyntaxException {

        try {

            parameters = PreProcessing.feedParameters(CliInput.getCliParameters(args));

            connection = parameters.connection();


        } catch (WrongParametersArgument e) {

            log.error("WrongParametersArgument");

        } catch (InterruptedException e) {

            log.error("InterruptedException");
        }




        analyzerService = new AnalyzerService(parameters);

        try {

            for (Path path : connection.getPaths()) {


                connection.getStringFromSource(path)
                        .map(LogParserService::parseLogWithPattern)
                        .forEach(analyzerService::analyze);
            }

        } catch (WrongLogArgument e) {

            log.error("WrongLogArgument");

        } catch (IOException e) {

            log.error("Enable to read logs");
        } catch (InterruptedException e) {
            log.error("InterruptedException in stream");
        }


        HttpResponseMapper.feedMap();


        parameters.format().createReport(ProcessingService.createLogStatistics(analyzerService));

        connection.disconnect();
    }
}
