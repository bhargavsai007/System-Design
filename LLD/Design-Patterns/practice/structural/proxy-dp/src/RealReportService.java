import java.util.HashMap;
import java.util.Map;

class RealReportService implements ReportService {
    private final Map<String, String> reports = new HashMap<>();

    RealReportService() {
        System.out.println("Connecting to database...");
        reports.put("R1", "Sales: 500");
        reports.put("R2", "Refunds: 20");
    }

    public String getReport(String id) {
        System.out.println("Loading " + id);
        if (!reports.containsKey(id)) {
            throw new IllegalArgumentException("No report " + id);
        }
        return reports.get(id);
    }

    public void deleteReport(String id) {
        System.out.println("Deleting " + id);
        reports.remove(id);
    }
}
