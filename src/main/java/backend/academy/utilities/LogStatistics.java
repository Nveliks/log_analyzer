package backend.academy.utilities;

import java.util.HashMap;

public record LogStatistics(Parameters parameters,
                            HashMap<Integer, Integer> responseCodes,
                            HashMap<String, Integer> resources,
                            long numberOfRequests,
                            int averageResponseSize,
                            int average50pSize,
                            int average95pSize) {

}
