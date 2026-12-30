public class ReportViewer {

    private final ReportService reportService;

    public ReportViewer(ReportService reportService) {
        this.reportService = reportService;
    }

    public void printReport(String id){

        System.out.println(reportService.getReport(id));
    }

    public void deleteReport(String id){

        reportService.deleteReport(id);
    }
}
