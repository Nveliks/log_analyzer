package backend.academy.utilities;

import backend.academy.exceptions.WrongFormatArgument;
import backend.academy.formats.Adoc;
import backend.academy.formats.Format;
import backend.academy.formats.Markdown;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import lombok.Getter;
import lombok.experimental.UtilityClass;
import lombok.extern.log4j.Log4j2;

@Log4j2
@UtilityClass
public class FormatUtilities {


    public static HashMap<Integer, ArrayList<Integer>> swapMapInt(HashMap<Integer, Integer> map) {
        HashMap<Integer, ArrayList<Integer>> swappedCodes = new HashMap<>();
        for (Map.Entry<Integer, Integer> keyValue : map.entrySet()) {
            swappedCodes.putIfAbsent(keyValue.getValue(), new ArrayList<>());
            swappedCodes.get(keyValue.getValue()).add(keyValue.getKey());
        }
        return swappedCodes;
    }

    public static HashMap<Integer, ArrayList<String>> swapMapStr(HashMap<String, Integer> map) {
        HashMap<Integer, ArrayList<String>> swappedCodes = new HashMap<>();
        for (Map.Entry<String, Integer> keyValue : map.entrySet()) {
            swappedCodes.putIfAbsent(keyValue.getValue(), new ArrayList<>());
            swappedCodes.get(keyValue.getValue()).add(keyValue.getKey());
        }
        return swappedCodes;
    }

    public static List<Integer> reverseSortedList(Set<Integer> list) {
        return list.stream().sorted(Comparator.reverseOrder()).toList();
    }

    public static String responseCodeTable(Format format, HashMap<Integer, Integer> responseCodes) {
        HashMap<Integer, ArrayList<Integer>> swappedCodes = FormatUtilities.swapMapInt(responseCodes);
        List<Integer> keys = FormatUtilities.reverseSortedList(swappedCodes.keySet());
        StringBuilder response = new StringBuilder();
        if (format.getClass() == Markdown.class) {
            for (Integer quantityOfCodes : keys) {
                for (Integer code : swappedCodes.get(quantityOfCodes).stream()
                        .sorted()
                        .toList()) {

                    response.append("| ")
                            .append(code)
                            .append(Markdown.PARTSOFCONTENT.BRACKETOFTABLE.message())
                            .append(HttpResponseMapper.getResponseStatusMessage(code))
                            .append(Markdown.PARTSOFCONTENT.BRACKETOFTABLE.message())
                            .append(quantityOfCodes)
                            .append(Markdown.PARTSOFCONTENT.RIGHTENDOFTABLE.message());
                }
            }
            return response.toString();
        } else if (format.getClass() == Adoc.class) {
            for (Integer quantityOfCodes : keys) {
                for (Integer code : swappedCodes.get(quantityOfCodes).stream()
                        .sorted()
                        .toList()) {
                    response.append("| ")
                            .append(code)
                            .append(Adoc.PARTSOFCONTENT.BRACKETOFTABLE.message())
                            .append(HttpResponseMapper.getResponseStatusMessage(code))
                            .append(Adoc.PARTSOFCONTENT.BRACKETOFTABLE.message())
                            .append(quantityOfCodes)
                            .append(Adoc.PARTSOFCONTENT.NEXTLINE.message());
                }
            }
            response.append(Adoc.PARTSOFCONTENT.STARTENDOFTABLE.message());
            return response.toString();

        } else {
            unsupportedFormat(format);
            throw new WrongFormatArgument();
        }
    }

    public static String resourcesTable(Format format, HashMap<String, Integer> resources) {
        HashMap<Integer, ArrayList<String>> swappedResources = FormatUtilities.swapMapStr(resources);
        List<Integer> keys = FormatUtilities.reverseSortedList(swappedResources.keySet());
        StringBuilder resourceTable = new StringBuilder();
        if (format.getClass() == Markdown.class) {
            for (Integer amountOfResourceUsage : keys) {
                for (String resource : swappedResources.get(amountOfResourceUsage).stream()
                        .sorted()
                        .toList()) {
                    resourceTable.append("| ")
                            .append(resource)
                            .append(Markdown.PARTSOFCONTENT.BRACKETOFTABLE.message())
                            .append(amountOfResourceUsage)
                            .append(Markdown.PARTSOFCONTENT.RIGHTENDOFTABLE.message());
                }
            }
            return resourceTable.toString();
        } else if (format.getClass() == Adoc.class) {
            for (Integer amountOfResourceUsage : keys) {

                for (String resource : swappedResources.get(amountOfResourceUsage).stream()
                        .sorted()
                        .toList()) {
                    resourceTable.append("| ")
                            .append(resource)
                            .append(Adoc.PARTSOFCONTENT.BRACKETOFTABLE.message())
                            .append(amountOfResourceUsage)
                            .append(Adoc.PARTSOFCONTENT.NEXTLINE.message());
                }
            }
            resourceTable.append(Adoc.PARTSOFCONTENT.STARTENDOFTABLE.message());

            return resourceTable.toString();
        } else {
            unsupportedFormat(format);
            throw new WrongFormatArgument();
        }
    }

    public static String filter(Parameters parameters) {
        if (parameters.filterField() != null) {
            if (parameters.format().getClass() == Markdown.class) {

                return METRIC.FILTERFIELD.sign + parameters.filterField().toString().toLowerCase()
                        + METRIC.NEXTSTRINGWITHVERTICALBAR.sign + METRIC.FILTERVALUE.sign + parameters.filterValue()
                        + METRIC.NEXTSTRINGWITHVERTICALBAR.sign;
            } else if (parameters.format().getClass() == Adoc.class) {
                return METRIC.FILTERFIELD.sign + parameters.filterField().toString().toLowerCase()
                        + METRIC.FILTERVALUE.sign + parameters.filterValue();
            }
        }
        return "";
    }


    private void unsupportedFormat(Format format) {
        log.error("Unsupported format: {}", format);
    }

    @Getter
    public enum METRIC {
        FILTERFIELD("| Filter field |\s"),
        FILTERVALUE(" | Filter value |\s"),
        NEXTSTRINGWITHVERTICALBAR("|\n");

        private final String sign;

        METRIC(String metric) {
            this.sign = metric;
        }

    }


}

