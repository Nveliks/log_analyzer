package backend.academy.utilities;

import backend.academy.connections.Connection;
import backend.academy.formats.Format;
import backend.academy.services.LogParserService.GROUPS;
import java.time.LocalDate;

public record Parameters(Connection connection, LocalDate from, LocalDate to, Format format, GROUPS filterField,
                         String filterValue) {
}
