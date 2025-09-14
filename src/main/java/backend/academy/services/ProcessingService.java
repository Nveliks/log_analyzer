package backend.academy.services;

import backend.academy.exceptions.WrongLogArgument;
import backend.academy.utilities.LogStatistics;
import java.io.File;
import java.io.IOException;
import java.nio.file.Path;
import java.util.regex.Pattern;
import lombok.experimental.UtilityClass;
import lombok.extern.log4j.Log4j2;


/*
ProcessingService класс с статическим методом processStreamOfLogs загружает логи в базу данных, метод checkPath
проверяет путь к файлу на parse traverse
 */
@Log4j2
@UtilityClass
public class ProcessingService {

    public static LogStatistics createLogStatistics(AnalyzerService analyzerService) {
        return new LogStatistics(analyzerService.parameters(), analyzerService.responseCodes(),
                analyzerService.resources(), analyzerService.numberOfRequests(), analyzerService.averageResponseSize,
                analyzerService.average50pSize(), analyzerService.average95pSize());
    }


    public static Path checkPath(String path) throws WrongLogArgument, IOException {
        File file = new File(path);
        return Path.of(file.getAbsolutePath());
    }

    public Pattern createPattern(String inputString) {
        StringBuilder patternBuilder = new StringBuilder(inputString);
        int index = 0;
        while (index < patternBuilder.length()) {
            if (patternBuilder.charAt(index) == '*') {
                patternBuilder.insert(index, '.');
                index += 2;
            } else if ((patternBuilder.charAt(index) == '(') || (patternBuilder.charAt(index) == ')')
                    || (patternBuilder.charAt(index) == '/')) {
                patternBuilder.insert(index, '\\');
                index += 2;
            } else {
                index++;
            }
        }
        return Pattern.compile(patternBuilder.toString(), Pattern.CASE_INSENSITIVE);
    }
}
