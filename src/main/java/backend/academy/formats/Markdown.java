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
public class Markdown implements Format {
    private LogStatistics logStatistics;
    private String from;
    private String to;


    @Override
    public void createReport(LogStatistics logStatistics) throws IOException {
        this.logStatistics = logStatistics;
        feedDate();
        Path path = Paths.get("src/result/report.md");
        Files.deleteIfExists(path);
        String contentOfReport = generalInformation();
        contentOfReport += requestedResources();
        contentOfReport += responseCodes();
        File file = path.toFile();

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(file, Charset.defaultCharset()))) {
            writer.write(contentOfReport);
        } catch (IOException e) {
            log.error("IOException", e);
        }
    }


    private void feedDate() {
        this.from = logStatistics.parameters().from() != null ? logStatistics.parameters().from().toString() : "-";
        this.to = logStatistics.parameters().to() != null ? logStatistics.parameters().to().toString() : "-";
    }

    private String generalInformation() {
        String generalInformationTable = """
                ### Log statistics
                #### General information
                | Metrics | Value |
                |:---------------------:|-------------:|
                """;
        String generalInformationStatistics = """
                | Start date |\s""" + from + """
                 |
                | End date |\s""" + to + """
                \s|
                | Number of requests |\s""" + logStatistics.numberOfRequests() + """
                 |
                | Average response size |\s""" + logStatistics.averageResponseSize() + """
                |
                | 50p answer size |\s""" + logStatistics.average50pSize() + """
                 |
                | 95p answer size |\s""" + logStatistics.average95pSize() + """
                 |
                """;
        return generalInformationTable + paths() + FormatUtilities.filter(logStatistics.parameters())
                + generalInformationStatistics;
    }

    private String paths() {
        StringBuilder files = new StringBuilder();

        Path[] paths = logStatistics.parameters().connection().getPaths();
        for (int i = 0; i < logStatistics.parameters().connection().getPaths().length; i++) {
            files.append("| File(s) | ")
                    .append(paths[i].getFileName())
                    .append(PARTSOFCONTENT.RIGHTENDOFTABLE.message());
        }
        return files.toString();
    }

    private String requestedResources() {
        String resources = """
                #### Requested resources
                | Resource | Quantity |
                |:---------------:|-----------:|
                """;
        resources += FormatUtilities.resourcesTable(new Markdown(), logStatistics.resources());

        return resources;
    }

    private String responseCodes() {

        String resources = """
                 #### Response codes
                | Code | Name | Quantity |
                |:---:|:---------------------:|-----------:|
                """;
        resources += FormatUtilities.responseCodeTable(new Markdown(), logStatistics.responseCodes());
        return resources;
    }

    @Getter
    public enum PARTSOFCONTENT {

        RIGHTENDOFTABLE(" |\n"),
        BRACKETOFTABLE(" | ");

        private final String message;

        PARTSOFCONTENT(String message) {
            this.message = message;
        }
    }

}
