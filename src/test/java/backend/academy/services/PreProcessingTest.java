package backend.academy.services;

import backend.academy.cli.CliInput;
import backend.academy.cli.CliParameters;
import backend.academy.connections.LocalConnection;
import backend.academy.connections.UrlConnection;
import backend.academy.exceptions.WrongParametersArgument;
import backend.academy.formats.Adoc;
import backend.academy.formats.Markdown;
import backend.academy.utilities.Parameters;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import java.io.IOException;
import java.net.URISyntaxException;
import java.time.LocalDate;

class PreProcessingTest {

    /*
    Необходим полный путь к файлу
    */
    @Test
    void shouldLocalConnectionFormatMarkDown() throws IOException, URISyntaxException, InterruptedException {
        CliParameters cliParameters = CliInput.getCliParameters(new String[]{"--path",
                "src/test/java/backend/academy/resources/Resources2/*.txt", "--from", "2024-01-01",
                "--to", "2024-05-17", "--format", "MARKDOWN", "--filter-field", "address", "--filter-value", "14.14.14.14"});
        Parameters parameters = PreProcessing.feedParameters(cliParameters);

        Assertions.assertEquals(LocalConnection.class, parameters.connection().getClass());
        Assertions.assertEquals(Markdown.class, parameters.format().getClass());
        Assertions.assertEquals(LocalDate.of(2024, 1, 1), (parameters.from()));
        Assertions.assertEquals(LocalDate.of(2024, 5, 17), (parameters.to()));
        Assertions.assertEquals("14.14.14.14", parameters.filterValue());
    }

    @Test
    void shouldURLConnectionFormatAdoc() throws IOException, URISyntaxException, InterruptedException {
        CliParameters cliParameters = CliInput.getCliParameters(new String[]{"--path",
                "https://raw.githubusercontent.com/elastic/examples/master/Common%20Data%20Formats/"
                        +
                        "nginx_logs/nginx_logs", "--from", "2023-01-01",
                "--to", "2023-05-17", "--format", "ADOC"});
        Parameters parameters = PreProcessing.feedParameters(cliParameters);

        Assertions.assertEquals(UrlConnection.class, parameters.connection().getClass());
        Assertions.assertEquals(Adoc.class, parameters.format().getClass());
        Assertions.assertEquals(LocalDate.of(2023, 1, 1), (parameters.from()));
        Assertions.assertEquals(LocalDate.of(2023, 5, 17), (parameters.to()));
    }

    @Test
    void shouldLocalConnectionWrongPathArgument() throws IOException, URISyntaxException {
        CliParameters cliParameters = CliInput.getCliParameters(new String[]{"--path",
                "I/Resources/*.txt", "--format", "markdown"});


        Assertions.assertThrowsExactly(WrongParametersArgument.class, () -> PreProcessing.feedParameters(cliParameters));
    }

    @Test
    void shouldUrlConnectionWrongPathArgument() throws IOException, URISyntaxException {
        CliParameters cliParameters = CliInput.getCliParameters(new String[]{"--path",
                "https://raw.githubusercontent.com/elastic/examples/master/Common20Data%20Formats/"
                        +
                        "nginx_logs/nginx_logs", "--format", "markdown"});

        Assertions.assertThrowsExactly(WrongParametersArgument.class, () -> PreProcessing.feedParameters(cliParameters));
    }

}