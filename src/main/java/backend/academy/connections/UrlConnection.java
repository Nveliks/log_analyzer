package backend.academy.connections;

import backend.academy.exceptions.WrongParametersArgument;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.file.Path;
import java.util.stream.Stream;
import lombok.Getter;
import lombok.extern.log4j.Log4j2;

@Log4j2
@Getter
public class UrlConnection implements Connection {

    private Path[] paths;
    private final HttpClient client = HttpClient.newHttpClient();
    private String stringPath;


    @Override
    public void connect(String stringPath) throws IOException, InterruptedException {

        HttpRequest request = HttpRequest.newBuilder().uri(URI.create(stringPath)).build();
        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

        if (response.statusCode() == HttpURLConnection.HTTP_OK) {
            paths = new Path[] {Path.of(stringPath)};

        } else {
            log.error("WrongParametersArgument: " + stringPath);
            throw new WrongParametersArgument();
        }
        this.stringPath = stringPath;
    }


    @Override
    public Stream<String> getStringFromSource(Path path) throws IOException, InterruptedException {
        HttpRequest request = HttpRequest.newBuilder().uri(URI.create(stringPath)).GET().build();
        HttpResponse<String> response1 = client.send(request, HttpResponse.BodyHandlers.ofString());
        return response1.body().lines();

    }


    @Override
    public Path[] getPaths() {
        return paths;
    }

    @Override
    public void disconnect() {

        if (client != null) {
            client.close();
        }
    }

}

