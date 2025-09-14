package backend.academy.cli;

import com.beust.jcommander.Parameter;
import lombok.Getter;
import lombok.ToString;

@Getter
@ToString
public class CliParameters {

    @Parameter(names = "--path",
            description = "Path to logs",
            required = true)
    private String path;

    @Parameter(names = "--from",
            description = "from time")
    private String from;

    @Parameter(names = "--to",
            description = "to time")
    private String to;

    @Parameter(names = "--format",
            description = "Output format")
    private String format;

    @Parameter(names = "--filter-field",
            description = "filter for logs")
    private String filter;

    @Parameter(names = "--filter-value",
            description = "value for filter")
    private String filterValue;
}
