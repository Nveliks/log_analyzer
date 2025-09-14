package backend.academy.services;

import backend.academy.cli.CliParameters;
import backend.academy.connections.Connection;
import backend.academy.connections.LocalConnection;
import backend.academy.connections.UrlConnection;
import backend.academy.exceptions.WrongParametersArgument;
import backend.academy.formats.Adoc;
import backend.academy.formats.Format;
import backend.academy.formats.Markdown;
import backend.academy.services.LogParserService.GROUPS;
import backend.academy.utilities.Parameters;
import java.io.IOException;
import java.net.URISyntaxException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeFormatterBuilder;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import lombok.experimental.UtilityClass;
import lombok.extern.slf4j.Slf4j;


/*
Препроцессинг статический класс с методом feedParameters, который возращает объект типа Parameters, происходит проверка
параметров ввода для анализа
 */
@Slf4j
@UtilityClass
public class PreProcessing {
    public static final Pattern FORMAT_MARKDOWN_REGEX = Pattern.compile("markdown", Pattern.CASE_INSENSITIVE);
    public static final Pattern FORMAT_ADOC_REGEX = Pattern.compile("adoc", Pattern.CASE_INSENSITIVE);
    public static final Pattern HTTP_REGEX = Pattern.compile("(https?://)");
    public static final DateTimeFormatter DATE_TIME_FORMATTER = new DateTimeFormatterBuilder()
            .appendPattern("yyyy-MM-dd")
            .toFormatter();


    public static Parameters feedParameters(CliParameters cliParameters)
            throws IOException, URISyntaxException, InterruptedException {
        Connection connection = chooseConnection(cliParameters.path());
        Format format = chooseTableFormat(cliParameters.format());
        connection.connect(cliParameters.path());
        if (cliParameters.filter() != null && cliParameters.filterValue() == null
                || cliParameters.filter() == null && cliParameters.filterValue() != null) {
            throw new WrongParametersArgument();
        }

        return new Parameters(connection, parseTime(cliParameters.from()), parseTime(cliParameters.to()), format,
                getFilterField(cliParameters.filter()), cliParameters.filterValue());
    }


    private static GROUPS getFilterField(String filter) {
        if (filter == null) {
            return null;
        }
        return switch (filter.toLowerCase()) {
            case ("address") -> GROUPS.ADDRESS;
            case ("remoteuser") -> GROUPS.REMOTEUSER;
            case ("method") -> GROUPS.METHOD;
            case ("resource") -> GROUPS.RESOURCE;
            case ("httpversion") -> GROUPS.HTTPVERSION;
            case ("status") -> GROUPS.STATUS;
            case ("bodybytes") -> GROUPS.BODYBYTES;
            case ("httprefer") -> GROUPS.HTTPREFERER;
            case ("httpuseragent") -> GROUPS.HTTPUSERAGENT;


            default -> throw new WrongParametersArgument();
        };
    }


    private static Connection chooseConnection(String path) {
        int index = path.indexOf("//");
        if (index != -1) {
            Matcher connectionMatcher = HTTP_REGEX.matcher(path.substring(0, index + 2));
            if (connectionMatcher.find()) {
                return new UrlConnection();
            } else {
                return new LocalConnection();
            }
        } else {
            return new LocalConnection();
        }
    }

    private static Format chooseTableFormat(String format) {
        Matcher formatMarkdownMatcher = FORMAT_MARKDOWN_REGEX.matcher(format);
        Matcher formatAdocMatcher = FORMAT_ADOC_REGEX.matcher(format);
        if (formatMarkdownMatcher.matches()) {
            return new Markdown();
        } else if (formatAdocMatcher.matches()) {
            return new Adoc();
        } else {
            return new Markdown();
        }
    }

    private static LocalDate parseTime(String time) {
        if (time != null) {
            return LocalDate.parse(time, DATE_TIME_FORMATTER);
        } else {
            return null;
        }
    }
}
