public class RegionFactoryProvider {

    public static RegionFactory forRegion(String code){


        if(code == null || code.isEmpty()){
            throw new IllegalArgumentException("Region code cannot be null or empty");
        }
        else if(code.equalsIgnoreCase("US")){
            return new UsFactory();
        } else if(code.equalsIgnoreCase("IN")){
            return new IndiaFactory();
        } else {
            throw new IllegalArgumentException("Region code not supported: " + code);
        }
    }
}
