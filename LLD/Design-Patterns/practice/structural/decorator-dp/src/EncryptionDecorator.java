public class EncryptionDecorator extends DataSourceDecorator{

    public EncryptionDecorator(DataSource dataSource) {
        super(dataSource);
    }

    @Override
    public void write(String data) {

        StringBuilder encryptedData = new StringBuilder();

        for(int i=0; i<data.length(); i++){
            encryptedData.append((char)(data.charAt(i) + 1));
        }

        dataSource.write(encryptedData.toString());
    }

    @Override
    public String read() {

        StringBuilder decryptedData = new StringBuilder();
        String data = dataSource.read();

        for(int i=0; i<data.length(); i++){
            decryptedData.append((char)(data.charAt(i) - 1));
        }

        return decryptedData.toString();
    }
}
