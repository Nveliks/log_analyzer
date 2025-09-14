package backend.academy.services;

import backend.academy.exceptions.WrongLogArgument;
import backend.academy.utilities.Log;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeFormatterBuilder;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import lombok.Getter;
import lombok.experimental.UtilityClass;
import lombok.extern.log4j.Log4j2;


/*
LogParserService статический класс с методом parseLogWithPattern, который на выход в качестве параметров принимает
строку лога типа NGINX и возвращает объект типа Log

 */
@Log4j2
@UtilityClass
public class LogParserService {
    public static final String REGEX = "(\\S+)\\s+";
    static DateTimeFormatter dateTimeFormatter = new DateTimeFormatterBuilder()
            .appendPattern("dd/MMM/yyyy:HH:mm:ss ")
            .appendOffset("+HHMM", "+0000")
            .toFormatter();

    private static final Pattern LOGPATTERN = Pattern.compile(REGEX
            + REGEX
            + REGEX
            + "\\[(.*?)]\\s+"
            + "\"(\\S+)\\s+(\\S+)\\s+(\\S+)\"\\s+"
            + "(\\d{3})\\s+"
            + "(\\d+|-)\\s+"
            + "\"(.*)\"\\s+"
            + "\"(.*)\"");



    public static Log parseLogWithPattern(String logMess) throws WrongLogArgument {
        Matcher matcher = LOGPATTERN.matcher(logMess);
        if (matcher.matches()) {
            String address = matcher.group(GROUPS.ADDRESS.group());
            String remoteUser = matcher.group(GROUPS.REMOTEUSER.group());
            ZonedDateTime time = ZonedDateTime.parse(matcher.group(GROUPS.TIME.group()), dateTimeFormatter);
            String[] request = new String[] {matcher.group(GROUPS.METHOD.group()),
                    matcher.group(GROUPS.RESOURCE.group()),
                    matcher.group(GROUPS.HTTPVERSION.group())};
            int status = Integer.parseInt(matcher.group(GROUPS.STATUS.group()));
            int bodyBytesSent = Integer.parseInt(matcher.group(GROUPS.BODYBYTES.group()));
            String httpReferer = matcher.group(GROUPS.HTTPREFERER.group());
            String httpUserAgent = matcher.group(GROUPS.HTTPUSERAGENT.group());
            return new Log(address, remoteUser, time, request, status, bodyBytesSent, httpReferer, httpUserAgent);

        } else {
            throw new WrongLogArgument();
        }
    }

    @Getter
    public enum GROUPS {
        ADDRESS(1),
        REMOTEUSER(3),
        TIME(4),
        METHOD(5),
        RESOURCE(6),
        HTTPVERSION(7),
        STATUS(8),
        BODYBYTES(9),
        HTTPREFERER(10),
        HTTPUSERAGENT(11);


        private final int group;

         GROUPS(int group) {
            this.group = group;
        }
    }
}
