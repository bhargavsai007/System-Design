public class DecoratorMain {

    public static void main(String[] args) {

        DataSource store = new InMemoryDataSource();

        DataSource source = new CompressionDecorator(new EncryptionDecorator(store));

        source.write("aaabbb"); // --> a3b3 --> b4c4

        System.out.println(source.read()); // aaabbb
        System.out.println(store.read());  // b4c4, what is really stored
    }
}
