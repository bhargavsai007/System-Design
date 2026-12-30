/**
 * <h2>Proxy Design Pattern (Structural)</h2>
 *
 * Provides a stand-in for another object that has the same interface and controls access to it.
 *
 * <p><b>Participants in this example:</b>
 * <ul>
 *   <li><b>Client:</b> {@link ReportViewer}</li>
 *   <li><b>Subject</b> (common interface): {@link ReportService}</li>
 *   <li><b>Real subject:</b> {@link RealReportService}</li>
 *   <li><b>Proxy:</b> {@link ReportServiceProxy}</li>
 * </ul>
 *
 * <p><b>Common types, all combined in this proxy:</b>
 * <ul>
 *   <li><b>Virtual:</b> creates the expensive {@link RealReportService} only when it is needed</li>
 *   <li><b>Protection:</b> allows only {@link Role#ADMIN} to delete a report</li>
 *   <li><b>Caching:</b> returns an already loaded report without calling the real service</li>
 * </ul>
 *
 * <p><b>When to use:</b> you want to add lazy loading, access checks or caching without changing
 * the real class or the client.
 *
 * <p><b>Pros:</b> the real class stays focused on its own job, and the client doesn't know it is
 * using a proxy.
 * <br><b>Cons:</b> an extra layer to maintain, and cached data can become stale.
 *
 * <p><b>Proxy vs Decorator vs Adapter:</b> a proxy keeps the same interface and controls access,
 * a decorator keeps the same interface and adds behaviour, and an adapter changes the interface.
 */
public class ProxyMain {

    public static void main(String[] args) {

        ReportViewer reportViewer = new ReportViewer(new ReportServiceProxy(Role.VIEWER));

        System.out.println("----------------------");

        reportViewer.printReport("R1");

        System.out.println("----------------------");

        reportViewer.printReport("R1");

        System.out.println("----------------------");

        ReportViewer reportViewer2 = new ReportViewer(new ReportServiceProxy(Role.VIEWER));

        try {
            reportViewer2.deleteReport("R1");
        }catch (SecurityException securityException){
            System.out.println(securityException.getMessage());
        }

        System.out.println("----------------------");

        ReportViewer reportViewer3 = new ReportViewer(new ReportServiceProxy(Role.ADMIN));
        reportViewer3.printReport("R1");
        System.out.println("----------------------");
        reportViewer3.deleteReport("R1");
        System.out.println("----------------------");

        try{
            reportViewer3.printReport("R1");
        }catch (Exception e){
            System.out.println(e.getMessage());
        }

    }
}
