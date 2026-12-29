public class InMemoryDataSource implements DataSource{

    private String data;

    @Override
    public void write(String data) {
        this.data = data;
    }

    @Override
    public String read() {
        return data;
    }
}
