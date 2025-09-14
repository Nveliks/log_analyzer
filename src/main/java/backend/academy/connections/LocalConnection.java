package backend.academy.connections;

import backend.academy.exceptions.WrongParametersArgument;
import backend.academy.services.ProcessingService;
import java.io.File;
import java.io.IOException;
import java.nio.file.FileVisitResult;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.SimpleFileVisitor;
import java.nio.file.attribute.BasicFileAttributes;
import java.util.ArrayList;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Stream;
import lombok.extern.log4j.Log4j2;

@Log4j2

public class LocalConnection implements Connection {
    private Path[] paths;
    private Pattern pattern;


    @Override
    public void connect(String stringPath) throws IOException {

        File absoluteFile = new File(stringPath).getAbsoluteFile();
        if (stringPath.contains("*")) {
            pattern = ProcessingService.createPattern(absoluteFile.toString());

            this.paths = findPaths(stringPath);
        } else {
            this.paths = onePath(stringPath);
        }
        if (paths.length == 0) {
            log.error("No connection found");
            throw new WrongParametersArgument();
        }
    }

    @Override
    public Stream<String> getStringFromSource(Path path) throws IOException {


            try {
                return Files.lines(path.toAbsolutePath());
            } catch (IOException e) {
                log.info(e.getMessage());
                return Stream.empty();
            }


    }

    @Override
    public Path[] getPaths() {
        return paths;
    }

    @Override
    public void disconnect() {

    }


    private Path[] onePath(String path) throws IOException {

        Path relative = ProcessingService.checkPath(path);
        return new Path[] {relative};
    }


    private Path[] findPaths(String path) throws IOException {
        ArrayList<Path> foundedPaths = new ArrayList<>();
        int indexOfStar = path.indexOf('*');
        String substringWithoutStar = path.substring(0, indexOfStar);
        String start = substringWithoutStar.substring(0, substringWithoutStar.lastIndexOf('/'));

        Path relative = ProcessingService.checkPath(start);
        File file = new File(String.join(File.separator, relative.toString()));
        try {
            Files.walkFileTree(relative, new SimpleFileVisitor<>() {
                @Override
                public FileVisitResult visitFile(Path file, BasicFileAttributes attrs) throws IOException {
                    Matcher matcher = pattern.matcher(file.toString());

                    if (matcher.matches()) {

                        Path relative = ProcessingService.checkPath(file.toString());

                        foundedPaths.add(relative.normalize());
                    }
                    return FileVisitResult.CONTINUE;
                }

                @Override
                public FileVisitResult visitFileFailed(Path file, IOException exc) {
                    return FileVisitResult.CONTINUE;
                }
            });

        } catch (IOException e) {
            log.error("caught IOException ");
        }
        return foundedPaths.toArray(new Path[0]);
    }
}
