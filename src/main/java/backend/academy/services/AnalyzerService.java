package backend.academy.services;

import backend.academy.services.LogParserService.GROUPS;
import backend.academy.utilities.Log;
import backend.academy.utilities.Parameters;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import lombok.Getter;

/*
Класс AnalyzerService иммет метод analyze
Фильтрует логи по дате, подсчитывает респондс коды, ресурсы средний ответ, 50 и 95 перцентиль и возвращает
объект типа LogStatistics
 */
@Getter
public class AnalyzerService {
    private final Parameters parameters;
    private final HashMap<Integer, Integer> responseCodes = new HashMap<>();
    private final HashMap<String, Integer> resources = new HashMap<>();
    private final ArrayList<Integer> listOfBytes = new ArrayList<>();
    int averageResponseSize;
    int average50pSize;
    int average95pSize;
    private long numberOfRequests = 0;
    private long sumOfBodySentences = 0;


    public AnalyzerService(Parameters parameters) {
        this.parameters = parameters;

    }

    public void analyze(Log log) {

        if (dateFilter(log.time().toLocalDate()) && parameterFilter(log, parameters.filterField(),
                parameters.filterValue())) {

            numberOfRequests++;

            averageResponseSize = countAverageResponseSize(log);


            feedResponseCodes(log);
            feedResources(log);
            addBodyOfBytes(log);
            average50pSize = countPercentileSize(UTILITIES.FIFTY.utilityInteger());
            average95pSize = countPercentileSize(UTILITIES.NINTYFIVE.utilityInteger());


        }
    }

    private boolean parameterFilter(Log log, GROUPS filter, String filterValue) {
        if (filterValue == null) {
            return true;
        }
        Pattern pattern = ProcessingService.createPattern(filterValue);
        return switch (filter) {
            case GROUPS.ADDRESS -> {
                Matcher adressMatcher = pattern.matcher(log.address());
                yield adressMatcher.matches();
            }
            case REMOTEUSER -> {
                Matcher remouteUserMatcher = pattern.matcher(log.remoteUser());
                yield remouteUserMatcher.matches();
            }
            case METHOD -> {
                Matcher methodMatcher = pattern.matcher(log.request()[UTILITIES.METHODINDEX.utilityInteger()]);
                yield methodMatcher.matches();
            }
            case RESOURCE -> {
                Matcher resourceMatcher = pattern.matcher(log.request()[UTILITIES.RESOURCEINDEX.utilityInteger()]);
                yield resourceMatcher.matches();
            }
            case HTTPVERSION -> {
                Matcher versionMatcher = pattern.matcher(log.request()[UTILITIES.HTTPVERSIONINDEX.utilityInteger()]);
                yield versionMatcher.matches();
            }
            case STATUS -> Integer.parseInt(filterValue) == log.status();
            case BODYBYTES -> Integer.parseInt(filterValue) == log.bodyBytesSent();
            case HTTPREFERER -> {
                Matcher httpRefererMatcher = pattern.matcher(log.httpReferer());
                yield httpRefererMatcher.matches();
            }
            case HTTPUSERAGENT -> {
                Matcher httpUserAgentMatcher = pattern.matcher(log.httpUserAgent());
                yield httpUserAgentMatcher.matches();
            }
            default -> false;
        };

    }

    private boolean dateFilter(LocalDate date) {
        if (parameters.from() != null && parameters.to() != null) {
            return date.isAfter(parameters.from())
                    && date.isBefore(parameters.to());
        } else if (parameters.from() != null) {
            return date.isAfter(parameters.from());
        } else if (parameters.to() != null) {
            return date.isBefore(parameters.to());
        }
        return true;
    }

    private void feedResponseCodes(Log log) {

        responseCodes.putIfAbsent(log.status(), 0);
        responseCodes.put(log.status(), responseCodes.get(log.status()) + 1);

    }

    private void feedResources(Log log) {
        resources.putIfAbsent(log.request()[UTILITIES.RESOURCEINDEX.utilityInteger()], 0);
        resources.put(log.request()[UTILITIES.RESOURCEINDEX.utilityInteger()],
                resources.get(log.request()[UTILITIES.RESOURCEINDEX.utilityInteger()]) + 1);

    }

    private int countAverageResponseSize(Log log) {
        sumOfBodySentences += log.bodyBytesSent();
        return (numberOfRequests > 0) ? (int) (sumOfBodySentences / numberOfRequests) : 0;
    }

    private int countPercentileSize(double percentage) {

        int index = (int) Math.ceil(percentage / UTILITIES.HUNDRED.utilityInteger() * numberOfRequests);
        return (numberOfRequests > 0) ? listOfBytes.stream().sorted().toList().get(index - 1) : 0;
    }

    private void addBodyOfBytes(Log log) {
        listOfBytes.add(log.bodyBytesSent());
    }


    @Getter
    public enum UTILITIES {
        METHODINDEX(0),
        RESOURCEINDEX(1),
        HTTPVERSIONINDEX(2),
        HUNDRED(100),
        FIFTY(50),
        NINTYFIVE(95);

        private final int utilityInteger;

        UTILITIES(int utilityiInteger) {
            this.utilityInteger = utilityiInteger;
        }
    }



}



