package backend.academy.connections;

import java.io.IOException;
import java.net.URISyntaxException;
import java.nio.file.Path;
import java.util.stream.Stream;

public interface Connection {

    void connect(String path) throws IOException, URISyntaxException, InterruptedException;

    void disconnect() throws IOException;

    Stream<String> getStringFromSource(Path path) throws IOException, URISyntaxException, InterruptedException;

    Path[] getPaths();
}
