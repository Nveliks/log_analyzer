package backend.academy.utilities;

import java.net.HttpURLConnection;
import java.util.HashMap;
import lombok.experimental.UtilityClass;

@UtilityClass
public class HttpResponseMapper {
    public static final Integer RANGE_NOT_SATISFIABLE = 416;
    public static final HashMap<Integer, String> RESPONSE_MAP = new HashMap<>();

    public static void feedMap() {
        RESPONSE_MAP.put(HttpURLConnection.HTTP_OK, "OK");
        RESPONSE_MAP.put(HttpURLConnection.HTTP_CREATED, "Created");
        RESPONSE_MAP.put(HttpURLConnection.HTTP_ACCEPTED, "Accepted");
        RESPONSE_MAP.put(HttpURLConnection.HTTP_NOT_AUTHORITATIVE, "Non-Authoritative Information");
        RESPONSE_MAP.put(HttpURLConnection.HTTP_NO_CONTENT, "No Content");
        RESPONSE_MAP.put(HttpURLConnection.HTTP_RESET, "Reset Content");
        RESPONSE_MAP.put(HttpURLConnection.HTTP_PARTIAL, "Partial Content");
        RESPONSE_MAP.put(HttpURLConnection.HTTP_MULT_CHOICE, "Multiple Choices");
        RESPONSE_MAP.put(HttpURLConnection.HTTP_MOVED_PERM, "Moved Permanently");
        RESPONSE_MAP.put(HttpURLConnection.HTTP_MOVED_TEMP, "Found");
        RESPONSE_MAP.put(HttpURLConnection.HTTP_SEE_OTHER, "See Other");
        RESPONSE_MAP.put(HttpURLConnection.HTTP_NOT_MODIFIED, "Not Modified");
        RESPONSE_MAP.put(HttpURLConnection.HTTP_USE_PROXY, "Use Proxy");
        RESPONSE_MAP.put(HttpURLConnection.HTTP_BAD_REQUEST, "Bad Request");
        RESPONSE_MAP.put(HttpURLConnection.HTTP_UNAUTHORIZED, "Unauthorized");
        RESPONSE_MAP.put(HttpURLConnection.HTTP_FORBIDDEN, "Forbidden");
        RESPONSE_MAP.put(HttpURLConnection.HTTP_NOT_FOUND, "Not Found");
        RESPONSE_MAP.put(HttpURLConnection.HTTP_BAD_METHOD, "Method Not Allowed");
        RESPONSE_MAP.put(HttpURLConnection.HTTP_NOT_ACCEPTABLE, "Not Acceptable");
        RESPONSE_MAP.put(HttpURLConnection.HTTP_PROXY_AUTH, "Proxy Authentication Required");
        RESPONSE_MAP.put(HttpURLConnection.HTTP_CLIENT_TIMEOUT, "Request Timeout");
        RESPONSE_MAP.put(HttpURLConnection.HTTP_CONFLICT, "Conflict");
        RESPONSE_MAP.put(HttpURLConnection.HTTP_GONE, "Gone");
        RESPONSE_MAP.put(HttpURLConnection.HTTP_LENGTH_REQUIRED, "Precondition Failed");
        RESPONSE_MAP.put(HttpURLConnection.HTTP_PRECON_FAILED, "Payload Too Large");
        RESPONSE_MAP.put(HttpURLConnection.HTTP_ENTITY_TOO_LARGE, "Request Entity Too Large");
        RESPONSE_MAP.put(HttpURLConnection.HTTP_REQ_TOO_LONG, "Request-URI Too Long");
        RESPONSE_MAP.put(HttpURLConnection.HTTP_UNSUPPORTED_TYPE, "Unsupported Media Type");
        RESPONSE_MAP.put(RANGE_NOT_SATISFIABLE, "Range Not Satisfiable");
        RESPONSE_MAP.put(HttpURLConnection.HTTP_INTERNAL_ERROR, "Internal Server Error");
        RESPONSE_MAP.put(HttpURLConnection.HTTP_NOT_IMPLEMENTED, "Not Implemented");
        RESPONSE_MAP.put(HttpURLConnection.HTTP_BAD_GATEWAY, "Bad Gateway");
        RESPONSE_MAP.put(HttpURLConnection.HTTP_UNAVAILABLE, "Service Unavailable");
        RESPONSE_MAP.put(HttpURLConnection.HTTP_GATEWAY_TIMEOUT, "Gateway Timeout");
        RESPONSE_MAP.put(HttpURLConnection.HTTP_VERSION, "HTTP Version Not Supported");
    }

    public static String getResponseStatusMessage(int responseCode) {
        return RESPONSE_MAP.getOrDefault(responseCode, "Unknown Response Code");
    }
}

