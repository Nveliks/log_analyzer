package backend.academy.formats;

import backend.academy.utilities.FormatUtilities;
import backend.academy.utilities.LogStatistics;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import lombok.Getter;
import lombok.extern.log4j.Log4j2;


@Log4j2
public class Adoc implements Format {
    private LogStatistics logStatistics;
    private String from;
    private String to;


    private void feedDate() {
        this.from = logStatistics.parameters().from() != null ? logStatistics.parameters().from().toString() : "-";
        this.to = logStatistics.parameters().to() != null ? logStatistics.parameters().to().toString() : "-";
    }

    @Override
    public void createReport(LogStatistics logStatistics) throws IOException {
        this.logStatistics = logStatistics;
        feedDate();

        String content = generaInformation();
        content += requestedResources();
        content += responseCodes();
        Path path = Paths.get("src/result/report.adoc");
        Files.deleteIfExists(path);
        File file = path.toFile();

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(file, Charset.defaultCharset()))) {
            writer.write(content);
        } catch (IOException e) {
            log.error("IOException", e);
        }
    }

    private String generaInformation() {
        String generalInformationTable = """
                == Log statistics
                === General information
                [cols="2*", options="header"]
                |===
                | Metrics   | Value
                \n
                """;
        String generalInformationStatistic  = """
                | Start date |\s""" + from + """
                | End date |\s""" + to + """
                | Number of requests |\s""" + logStatistics.numberOfRequests() + """
                | Average response size |\s""" + logStatistics.averageResponseSize() + """
                | 50p answer size |\s""" + logStatistics.average50pSize() + """
                | 95p answer size |\s""" + logStatistics.average95pSize() + """
                \n
                |===
                """;
        if (logStatistics.parameters().filterField() != null) {
            return generalInformationTable + paths() + FormatUtilities.filter(logStatistics.parameters())
                    + generalInformationStatistic;

        }
        return generalInformationTable + paths() + generalInformationStatistic;
    }

    private String paths() {
        StringBuilder files = new StringBuilder();

        Path[] paths = logStatistics.parameters().connection().getPaths();
        for (int i = 0; i < logStatistics.parameters().connection().getPaths().length; i++) {
            files.append("| File(s) | ").append(paths[i].getFileName()).append(PARTSOFCONTENT.NEXTLINE.message());
        }


        return files.toString();
    }

    private String requestedResources() {
        String resources = """
                === Requested resources
                [cols="2*", options="header"]
                |===
                | Resource | Quantity
                """;
        resources += FormatUtilities.resourcesTable(new Adoc(), logStatistics.resources());

        return resources;
    }

    private String responseCodes() {
        String response = """
                === Response codes
                [cols="3*", options="header"]
                |===
                | Code | Name | Quantity
                """;
        response += FormatUtilities.responseCodeTable(new Adoc(), logStatistics.responseCodes());

        return response;
    }

    @Getter
    public enum PARTSOFCONTENT {

        NEXTLINE("\n"),
        BRACKETOFTABLE(" | "),
        STARTENDOFTABLE("|===\n");

        private final String message;

        PARTSOFCONTENT(String message) {
            this.message = message;
        }
    }
}

