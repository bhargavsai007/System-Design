public abstract class DataSourceDecorator implements DataSource{

    protected  DataSource dataSource;

    public DataSourceDecorator(DataSource dataSource) {

        if(dataSource == null){
            throw new IllegalArgumentException("DataSource cannot be null");
        }
        this.dataSource = dataSource;
    }


}
