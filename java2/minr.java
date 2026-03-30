import java.io.*;
import java.time.*;
import java.time.format.DateTimeFormatter;
import java.util.*;

public class minr {

    static final int HOURS = 24;

    static final Map<String, List<Integer>> TARGET = Map.of(
            "Security", Arrays.asList(1102, 4625, 4672, 4688, 4720, 4724),
            "System", Arrays.asList(41, 6008, 7045),
            "Application", Arrays.asList(1000)
    );

    static final String EVENTS_FILE = "variant19_events.csv";
    static final String REPORT_FILE = "variant19_report.txt";
    static final String SCRIPT_LOG = "variant19_script_log.txt";

    public static void main(String[] args) {

        LocalDateTime startTime = LocalDateTime.now();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

        int totalEvents = 0;
        Map<Integer, Integer> eventCount = new HashMap<>();

        try (PrintWriter csvWriter = new PrintWriter(new FileWriter(EVENTS_FILE));
             PrintWriter logWriter = new PrintWriter(new FileWriter(SCRIPT_LOG))) {

            csvWriter.println("Time,Log,EventID,Message");

            logWriter.println("Start time: " + startTime.format(formatter));
            logWriter.println("Analyzing last " + HOURS + " hours");
            logWriter.println("-------------------------------------");

            for (String logName : TARGET.keySet()) {

                List<Integer> eventIds = TARGET.get(logName);
                String idFilter = buildIdFilter(eventIds);

                String query = String.format(
                        "*[System[(%s) and TimeCreated[timediff(@SystemTime) <= %d]]]",
                        idFilter,
                        HOURS * 3600000
                );

                String command = String.format(
                        "wevtutil qe %s /q:\"%s\" /f:text",
                        logName,
                        query
                );

                logWriter.println("Executing: " + command);

                try {
                    ProcessBuilder pb = new ProcessBuilder("cmd.exe", "/c", command);
                    Process process = pb.start();

                    BufferedReader reader = new BufferedReader(
                            new InputStreamReader(process.getInputStream()));

                    BufferedReader errorReader = new BufferedReader(
                            new InputStreamReader(process.getErrorStream()));

                    String line;
                    StringBuilder eventBlock = new StringBuilder();
                    Integer currentEventId = null;
                    String currentTime = "";

                    while ((line = reader.readLine()) != null) {

                        if (line.contains("Event ID:")) {
                            currentEventId = Integer.parseInt(line.replaceAll("\\D+", ""));
                        }

                        if (line.contains("Date:")) {
                            currentTime = line.replace("Date:", "").trim();
                        }

                        eventBlock.append(line).append(" ");

                        if (line.trim().isEmpty() && currentEventId != null) {
                            totalEvents++;
                            eventCount.put(currentEventId,
                                    eventCount.getOrDefault(currentEventId, 0) + 1);

                            csvWriter.printf("\"%s\",\"%s\",\"%d\",\"%s\"%n",
                                    currentTime,
                                    logName,
                                    currentEventId,
                                    eventBlock.toString().replace("\"", "'"));

                            eventBlock.setLength(0);
                            currentEventId = null;
                        }
                    }

                    // Обработка последнего события (если нет пустой строки в конце)
                    if (currentEventId != null) {
                        totalEvents++;
                        eventCount.put(currentEventId,
                                eventCount.getOrDefault(currentEventId, 0) + 1);

                        csvWriter.printf("\"%s\",\"%s\",\"%d\",\"%s\"%n",
                                currentTime,
                                logName,
                                currentEventId,
                                eventBlock.toString().replace("\"", "'"));
                    }

                    // Чтение ошибок
                    String err;
                    while ((err = errorReader.readLine()) != null) {
                        logWriter.println("ERROR: " + err);
                    }

                    process.waitFor();

                } catch (Exception e) {
                    logWriter.println("Access error for log: " + logName);
                    logWriter.println("Exception: " + e.getMessage());
                }
            }

            logWriter.println("-------------------------------------");
            logWriter.println("Total events found: " + totalEvents);
            logWriter.println("Script finished successfully.");

        } catch (IOException e) {
            System.out.println("File error: " + e.getMessage());
        }

        generateReport(eventCount);
    }

    private static String buildIdFilter(List<Integer> ids) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < ids.size(); i++) {
            sb.append("EventID=").append(ids.get(i));
            if (i < ids.size() - 1) sb.append(" or ");
        }
        return sb.toString();
    }

    private static void generateReport(Map<Integer, Integer> eventCount) {

        try (PrintWriter writer = new PrintWriter(new FileWriter(REPORT_FILE))) {

            writer.println("Variant 19 Security Report");
            writer.println("================================");
            writer.println("Events by ID:");

            List<Integer> sortedIds = new ArrayList<>(eventCount.keySet());
            Collections.sort(sortedIds);

            for (Integer id : sortedIds) {
                writer.println("EventID " + id + " → " + eventCount.get(id));
            }

            writer.println("\nPotential Incident Indicators:");
            writer.println("4625 - Possible brute force");
            writer.println("1102 - Log clearing attempt");
            writer.println("4688 - Suspicious process execution");
            writer.println("7045 - Service installation");

            writer.println("\nRecommended Protection Measures:");
            writer.println("- Enable account lockout policy");
            writer.println("- Enable MFA for admins");
            writer.println("- Monitor service creation");
            writer.println("- Centralized logging (SIEM)");

            writer.println("\nReport generated at: " +
                    LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")));

        } catch (IOException e) {
            System.out.println("Report generation error: " + e.getMessage());
        }
//        ArrayIndexOutOfBoundsException
    }
}