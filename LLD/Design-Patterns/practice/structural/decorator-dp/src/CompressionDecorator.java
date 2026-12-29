public class CompressionDecorator extends DataSourceDecorator {

    public CompressionDecorator(DataSource dataSource) {
        super(dataSource);
    }

    @Override
    public void write(String data) {
        String compressedData = compress(data);
        dataSource.write(compressedData);
    }

    @Override
    public String read() {
        String data = dataSource.read();
        return decompress(data);
    }

    private String compress(String data) {

        int count=1;
        char currentChar=data.charAt(0);
        StringBuilder stringBuilder = new StringBuilder();

        for(int i=1; i<data.length(); i++){
            if(data.charAt(i)==currentChar){
                count++;
            }else{
                stringBuilder.append(currentChar);
                stringBuilder.append(count);
                currentChar=data.charAt(i);
                count=1;
            }
        }
        stringBuilder.append(currentChar);
        stringBuilder.append(count);

        return stringBuilder.toString();
    }

    private String decompress(String data) {

        StringBuilder stringBuilder = new StringBuilder();

        for(int i=0; i<data.length(); i+=2){
            char currentChar=data.charAt(i);
            int count=Integer.parseInt(String.valueOf(data.charAt(i+1)));

            stringBuilder.append(String.valueOf(currentChar).repeat(Math.max(0, count)));
        }

        return stringBuilder.toString();
    }
}
