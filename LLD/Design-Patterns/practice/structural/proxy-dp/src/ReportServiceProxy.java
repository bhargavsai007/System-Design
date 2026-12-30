import java.util.HashMap;
import java.util.Map;

public class ReportServiceProxy implements ReportService{

    private ReportService reportService;
    private final Role role;
    private final Map<String, String> cache;

    public ReportServiceProxy(Role role) {
        this.role = role;
        cache = new HashMap<>();
    }

    private void createReportService() {
        if (reportService == null)
            reportService = new RealReportService();
    }

    @Override
    public String getReport(String id) {

        createReportService();

        if (cache.containsKey(id)) {
//            System.out.println("Returning cached report " + id);
            return cache.get(id);
        }
        else{
            String report = reportService.getReport(id);
            cache.put(id, report);
            return report;
        }
    }

    @Override
    public void deleteReport(String id) {

        if(role == Role.ADMIN) {
            createReportService();
            reportService.deleteReport(id);
            cache.remove(id);
        } else {
            throw new SecurityException("Not allowed to delete report");
        }

    }
}
