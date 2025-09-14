package backend.academy.formats;

import backend.academy.connections.LocalConnection;
import backend.academy.utilities.HttpResponseMapper;
import backend.academy.utilities.LogStatistics;
import backend.academy.utilities.Parameters;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import java.io.BufferedReader;
import java.io.IOException;
import java.net.URISyntaxException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDate;
import java.util.HashMap;

class MarkdownTest {
    private LogStatistics logStatistics;
    private final Markdown markdown = new Markdown();

    private void feedStatistics() {

        logStatistics = new LogStatistics(new Parameters(new LocalConnection(), null, null, new Markdown(),
                null, null),
                new HashMap<>(), new HashMap<>(), 0, 0, 0, 0);
    }

    private void feedStatistics2() {
        HttpResponseMapper.feedMap();
        logStatistics = new LogStatistics(new Parameters(new LocalConnection(),
                LocalDate.of(2018, 5, 14), LocalDate.of(2018, 6, 14),
                new Markdown(), null, null),
                new HashMap<>(), new HashMap<>(), 5, 115, 120,
                300);
        logStatistics.responseCodes().put(404, 3);
        logStatistics.responseCodes().put(500, 2);
        logStatistics.resources().put("text.txt", 1);
        logStatistics.resources().put("text1.txt", 2);
    }


    @Test
    void shouldCreateMarkdownFileWithZeroFields() throws IOException, URISyntaxException, InterruptedException {
        feedStatistics();
        String stringPath = "src/result/report.md";
        Path path1 = Paths.get(stringPath);
        Files.deleteIfExists(path1);
        Path path2 = Paths.get("src/test/java/backend/academy/resources/FileWithZeroFieldsMarkdown.txt");
        logStatistics.parameters().connection().connect(path2.toString());
        markdown.createReport(logStatistics);


        Assertions.assertEquals(-1L, Utility.filesCompareByLine(path1, path2));
    }

    @Test
    void shouldCreateMarkdownFileWithFields() throws IOException, URISyntaxException, InterruptedException {
        feedStatistics2();
        String stringPath = "src/result/report.md";
        Path path1 = Paths.get(stringPath);
        Files.deleteIfExists(path1);
        Path path2 = Paths.get("src/test/java/backend/academy/resources/FileWithFieldsMarkdown.txt");
        logStatistics.parameters().connection().connect(path2.toString());
        markdown.createReport(logStatistics);

        Assertions.assertEquals(-1L, Utility.filesCompareByLine(path1, path2));
    }

}