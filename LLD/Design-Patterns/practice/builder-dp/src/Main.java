public class Main {

    public static void main(String[] args) {

        HttpRequest request1 = HttpRequest.builder("https://api.shop.com/orders", HttpMethod.POST)
                .addHeaders("Content-Type", "application/json")
                .addHeaders("Authorization", "Bearer <token>")
                .addHeaders("Content-Type", "application/text")
                .body("{\"item\":\"book\"}")
                .timeoutMs(5000)
                .build();


        System.out.println("Request 1:- "+request1);
        System.out.println("--------------------------------");

        HttpRequest request2 = HttpRequest.builder("https://api.shop.com/orders", HttpMethod.GET)
                .build();

        System.out.println("Request 2:- "+request2);
        System.out.println("--------------------------------");

        try {
            HttpRequest request3 = HttpRequest.builder("https://api.shop.com/orders", HttpMethod.GET)
                    .body("{\"item\":\"book\"}")
                    .build();
            System.out.println("Request 3:- " + request3);
        }
        catch (IllegalArgumentException e) {
            System.out.println("Request 3 failed: " + e.getMessage());
        }

        System.out.println("--------------------------------");


        HttpRequest.HttpRequestBuilder httpRequestBuilder = HttpRequest.builder("https://api.shop.com/orders", HttpMethod.POST)
                .addHeaders("Content-Type", "application/json")
                .addHeaders("Authorization", "Bearer <token>")
                .body("{\"item\":\"book\"}")
                .timeoutMs(5000);


        HttpRequest request4 =  httpRequestBuilder
                .build();

        HttpRequest request5 =  httpRequestBuilder
                .addHeaders("Content-Type", "application/text")
                .addHeaders("Content-Length", "123")
                .build();

        System.out.println("Request 4:- "+request4);
        System.out.println("--------------------------------");
        System.out.println("Request 5:- "+request5);
        System.out.println("--------------------------------");

    }
}
