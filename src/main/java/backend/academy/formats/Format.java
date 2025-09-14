package backend.academy.formats;

import backend.academy.utilities.LogStatistics;
import java.io.IOException;

public interface Format {

    void createReport(LogStatistics logStatistics) throws IOException;


}
