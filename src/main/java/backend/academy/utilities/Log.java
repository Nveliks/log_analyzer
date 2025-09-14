package backend.academy.utilities;

import java.time.ZonedDateTime;

public record Log(String address, String remoteUser, ZonedDateTime time, String[] request, int status,
                  int bodyBytesSent, String httpReferer, String httpUserAgent) {}
