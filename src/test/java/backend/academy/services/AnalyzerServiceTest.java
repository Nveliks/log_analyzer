package backend.academy.services;

import backend.academy.connections.LocalConnection;
import backend.academy.formats.Markdown;
import backend.academy.utilities.Log;
import backend.academy.utilities.LogStatistics;
import backend.academy.utilities.Parameters;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import java.time.LocalDate;
import java.util.Arrays;
import java.util.stream.Stream;

class AnalyzerServiceTest {
    private Stream<String> stream;
    private Parameters parameters;


    private void feedDataBase1() {
//        Parameters parameters = new Parameters(new LocalConnection(),
//                LocalDate.of(2015, 4, 17),
//                LocalDate.of(2015, 6, 17), new Markdown(), null, null);
        String[] logs = new String[]{"217.168.17.5 - - [17/May/2025:08:05:12 +0000] \"GET "
                +
                "/downloads/product_1 HTTP/1.1\" 200 3316 \"-\" \"-\"", "93.180.71.3 - - [17/May/2015:08:05:27 +0000] \"PUSH "
                +
                "/downloads/product_2 HTTP/1.2\" 304 0 \"-\" \"Debian APT-HTTP/1.3 (0.8.16~exp12ubuntu10.21)\""};

        stream = Arrays.stream(logs);
    }
    @Test
    void shouldFilterRemoteUserAndAnalyze() {
        Parameters parameters = new Parameters(new LocalConnection(),
                LocalDate.of(2015, 4, 17),
                LocalDate.of(2026, 6, 17), new Markdown(), LogParserService.GROUPS.REMOTEUSER,
                "-");
        feedDataBase1();
        AnalyzerService analyzerService = new AnalyzerService(parameters);
        stream.forEach(stringLog -> {
            Log log = LogParserService.parseLogWithPattern(stringLog);
            analyzerService.analyze(log);
        });
        LogStatistics logStatistics = ProcessingService.createLogStatistics(analyzerService);

        Assertions.assertEquals(2, logStatistics.numberOfRequests());
        Assertions.assertEquals(0, logStatistics.average50pSize());
        Assertions.assertEquals(3316, logStatistics.average95pSize());
        Assertions.assertEquals(1, logStatistics.resources().get("/downloads/product_1"));
        Assertions.assertEquals(1, logStatistics.resources().get("/downloads/product_2"));
    }

    @Test
    void shouldFilterMethodAndAnalyze() {
        Parameters parameters = new Parameters(new LocalConnection(),
                LocalDate.of(2015, 4, 17),
                LocalDate.of(2026, 6, 17), new Markdown(), LogParserService.GROUPS.METHOD,
                "PUSH");
        feedDataBase1();
        AnalyzerService analyzerService = new AnalyzerService(parameters);
        stream.forEach(stringLog -> {
            Log log = LogParserService.parseLogWithPattern(stringLog);
            analyzerService.analyze(log);
        });
        LogStatistics logStatistics = ProcessingService.createLogStatistics(analyzerService);

        Assertions.assertEquals(1, logStatistics.numberOfRequests());
        Assertions.assertEquals(0, logStatistics.average50pSize());
        Assertions.assertEquals(0, logStatistics.average95pSize());
        Assertions.assertEquals(1, logStatistics.resources().get("/downloads/product_2"));
    }

    @Test
    void shouldFilterResourceAndAnalyze() {
        Parameters parameters = new Parameters(new LocalConnection(),
                LocalDate.of(2015, 4, 17),
                LocalDate.of(2026, 6, 17), new Markdown(), LogParserService.GROUPS.RESOURCE,
                "/downloads/product_2");
        feedDataBase1();
        AnalyzerService analyzerService = new AnalyzerService(parameters);
        stream.forEach(stringLog -> {
            Log log = LogParserService.parseLogWithPattern(stringLog);
            analyzerService.analyze(log);
        });
        LogStatistics logStatistics = ProcessingService.createLogStatistics(analyzerService);

        Assertions.assertEquals(1, logStatistics.numberOfRequests());
        Assertions.assertEquals(0, logStatistics.average50pSize());
        Assertions.assertEquals(0, logStatistics.average95pSize());
        Assertions.assertEquals(1, logStatistics.resources().get("/downloads/product_2"));
    }

    @Test
    void shouldFilterHTTPVERSIONAndAnalyze() {
        Parameters parameters = new Parameters(new LocalConnection(),
                LocalDate.of(2015, 4, 17),
                LocalDate.of(2026, 6, 17), new Markdown(), LogParserService.GROUPS.HTTPVERSION,
                "HTTP/1.2");
        feedDataBase1();
        AnalyzerService analyzerService = new AnalyzerService(parameters);
        stream.forEach(stringLog -> {
            Log log = LogParserService.parseLogWithPattern(stringLog);
            analyzerService.analyze(log);
        });
        LogStatistics logStatistics = ProcessingService.createLogStatistics(analyzerService);

        Assertions.assertEquals(1, logStatistics.numberOfRequests());
        Assertions.assertEquals(0, logStatistics.average50pSize());
        Assertions.assertEquals(0, logStatistics.average95pSize());
        Assertions.assertEquals(1, logStatistics.resources().get("/downloads/product_2"));
    }

    @Test
    void shouldFilterStatusAndAnalyze() {
        Parameters parameters = new Parameters(new LocalConnection(),
                LocalDate.of(2015, 4, 17),
                LocalDate.of(2026, 6, 17), new Markdown(), LogParserService.GROUPS.STATUS,
                "304");
        feedDataBase1();
        AnalyzerService analyzerService = new AnalyzerService(parameters);
        stream.forEach(stringLog -> {
            Log log = LogParserService.parseLogWithPattern(stringLog);
            analyzerService.analyze(log);
        });
        LogStatistics logStatistics = ProcessingService.createLogStatistics(analyzerService);

        Assertions.assertEquals(1, logStatistics.numberOfRequests());
        Assertions.assertEquals(0, logStatistics.average50pSize());
        Assertions.assertEquals(0, logStatistics.average95pSize());
        Assertions.assertEquals(1, logStatistics.resources().get("/downloads/product_2"));
    }

    @Test
    void shouldFilterBytesAndAnalyze() {
        Parameters parameters = new Parameters(new LocalConnection(),
                LocalDate.of(2015, 4, 17),
                LocalDate.of(2026, 6, 17), new Markdown(), LogParserService.GROUPS.BODYBYTES,
                "0");
        feedDataBase1();
        AnalyzerService analyzerService = new AnalyzerService(parameters);
        stream.forEach(stringLog -> {
            Log log = LogParserService.parseLogWithPattern(stringLog);
            analyzerService.analyze(log);
        });
        LogStatistics logStatistics = ProcessingService.createLogStatistics(analyzerService);

        Assertions.assertEquals(1, logStatistics.numberOfRequests());
        Assertions.assertEquals(0, logStatistics.average50pSize());
        Assertions.assertEquals(0, logStatistics.average95pSize());
        Assertions.assertEquals(1, logStatistics.resources().get("/downloads/product_2"));
    }

    @Test
    void shouldFilterHttprefererAndAnalyze() {
        Parameters parameters = new Parameters(new LocalConnection(),
                LocalDate.of(2015, 4, 17),
                LocalDate.of(2026, 6, 17), new Markdown(), LogParserService.GROUPS.HTTPREFERER,
                "-");
        feedDataBase1();
        AnalyzerService analyzerService = new AnalyzerService(parameters);
        stream.forEach(stringLog -> {
            Log log = LogParserService.parseLogWithPattern(stringLog);
            analyzerService.analyze(log);
        });
        LogStatistics logStatistics = ProcessingService.createLogStatistics(analyzerService);

        Assertions.assertEquals(2, logStatistics.numberOfRequests());
        Assertions.assertEquals(0, logStatistics.average50pSize());
        Assertions.assertEquals(3316, logStatistics.average95pSize());
        Assertions.assertEquals(1, logStatistics.resources().get("/downloads/product_2"));
    }

    @Test
    void shouldFilterHttpUserAgentAndAnalyze() {
        Parameters parameters = new Parameters(new LocalConnection(),
                LocalDate.of(2015, 4, 17),
                LocalDate.of(2026, 6, 17), new Markdown(), LogParserService.GROUPS.HTTPUSERAGENT,
                "Debian APT-HTTP/1.3 (0.8.16~exp12ubuntu10.21)");
        feedDataBase1();
        AnalyzerService analyzerService = new AnalyzerService(parameters);
        stream.forEach(stringLog -> {
            Log log = LogParserService.parseLogWithPattern(stringLog);
            analyzerService.analyze(log);
            System.out.println(log.httpUserAgent());
        });
        LogStatistics logStatistics = ProcessingService.createLogStatistics(analyzerService);

        Assertions.assertEquals(1, logStatistics.numberOfRequests());
        Assertions.assertEquals(0, logStatistics.average50pSize());
        Assertions.assertEquals(0, logStatistics.average95pSize());
        Assertions.assertEquals(1, logStatistics.resources().get("/downloads/product_2"));
    }



    @Test
    void shouldAnalyze() {
        Parameters parameters = new Parameters(new LocalConnection(),
                LocalDate.of(2015, 4, 17),
                LocalDate.of(2026, 6, 17), new Markdown(), null, null);
        feedDataBase1();
        AnalyzerService analyzerService = new AnalyzerService(parameters);
        stream.forEach(stringLog -> {
            Log log = LogParserService.parseLogWithPattern(stringLog);
            analyzerService.analyze(log);
        });
        LogStatistics logStatistics = ProcessingService.createLogStatistics(analyzerService);

        Assertions.assertEquals(2, logStatistics.numberOfRequests());
        Assertions.assertEquals(0, logStatistics.average50pSize());
        Assertions.assertEquals(3316, logStatistics.average95pSize());
        Assertions.assertEquals(1, logStatistics.resources().get("/downloads/product_1"));
        Assertions.assertEquals(1, logStatistics.resources().get("/downloads/product_2"));
    }

    @Test
    void shouldAnalyzeAndFilter() {
        feedDataBase1();
        Parameters parameters = new Parameters(new LocalConnection(),
                LocalDate.of(2015, 4, 17),
                LocalDate.of(2015, 6, 17), new Markdown(), null, null);
        AnalyzerService analyzerService = new AnalyzerService(parameters);
        stream.forEach(stringLog -> {
            Log log = LogParserService.parseLogWithPattern(stringLog);
            analyzerService.analyze(log);
        });
        LogStatistics logStatistics = ProcessingService.createLogStatistics(analyzerService);

        Assertions.assertEquals(1, logStatistics.numberOfRequests());
        Assertions.assertEquals(0, logStatistics.average50pSize());
        Assertions.assertEquals(0, logStatistics.average95pSize());
        Assertions.assertEquals(1, logStatistics.resources().get("/downloads/product_2"));
    }

    @Test
    void shouldAnalyzeEmptyList() {
        feedDataBase1();
        Parameters parameters = new Parameters(new LocalConnection(),
                LocalDate.of(2014, 4, 17),
                LocalDate.of(2014, 6, 17), new Markdown(), null, null);
        AnalyzerService analyzerService = new AnalyzerService(parameters);
        stream.forEach(stringLog -> {
            Log log = LogParserService.parseLogWithPattern(stringLog);
            analyzerService.analyze(log);
        });
        LogStatistics logStatistics = ProcessingService.createLogStatistics(analyzerService);

        Assertions.assertEquals(0, logStatistics.numberOfRequests());
        Assertions.assertEquals(0, logStatistics.average50pSize());
        Assertions.assertEquals(0, logStatistics.average95pSize());
        Assertions.assertTrue(logStatistics.resources().isEmpty());
    }

}