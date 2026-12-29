public class LoggingDecorator extends DataSourceDecorator {

    public LoggingDecorator(DataSource dataSource) {
        super(dataSource);
    }

    @Override
    public void write(String data) {
        System.out.printf("LoggingDecorator: Writing data: %s with length %d%n", data, data.length());
        dataSource.write(data);
    }

    @Override
    public String read() {

        String data = dataSource.read();
        System.out.printf("LoggingDecorator: Reading data: %s with length %d%n", data, data.length());
        return data;
    }
}
