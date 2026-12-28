import java.util.HashMap;
import java.util.Map;

public class HttpRequest {

    private final String url;
    private final HttpMethod httpMethod;
    private final Map<String, String> headers;
    private final long timeoutMs;
    private final String body;
    private final int retries;


    private HttpRequest(HttpRequestBuilder builder) {



        if(builder.httpMethod.equals(HttpMethod.GET) && builder.body != null) {
            throw new IllegalArgumentException("GET request cannot have a body");
        }

        if((builder.httpMethod.equals(HttpMethod.POST) || builder.httpMethod.equals(HttpMethod.PUT)) && builder.body == null) {
            throw new IllegalArgumentException("POST and PUT requests must have a body");
        }

        if(builder.timeoutMs<=0 || !(builder.retries>=0 && builder.retries<=5)) {
            throw new IllegalArgumentException("Timeout must be greater than 0 and retries must be between 0 and 5");
        }

        this.url = builder.url;
        this.httpMethod = builder.httpMethod;
        this.headers = new HashMap<>(builder.headers);
        this.timeoutMs = builder.timeoutMs;
        this.body = builder.body;
        this.retries = builder.retries;

//        System.out.println("HttpRequest created with url: " + url + "\n httpMethod: " + httpMethod + "\n headers: " + headers +
//                "\n timeoutMs: " + timeoutMs + "\n body: " + body + "\n retries: " + retries);
    }

    @Override
    public String toString() {
        return "HttpRequest{" +  '\n' +
                "url='" + url + '\n' +
                "httpMethod=" + httpMethod + '\n' +
                "headers=" + headers + '\n' +
                "timeoutMs=" + timeoutMs + '\n' +
                "body='" + body + '\'' + '\n' +
                "retries=" + retries + '\'' + '\n' +
                '}';
    }

    public static HttpRequestBuilder builder(String url, HttpMethod httpMethod) {

        if(url == null || url.isBlank()) {
            throw new IllegalArgumentException("URL cannot be null or empty");
        }

        if(httpMethod == null) {
            throw new IllegalArgumentException("HTTP Method cannot be null");
        }
        return new HttpRequestBuilder(url, httpMethod);
    }

    public static class HttpRequestBuilder{

        private String url;
        private HttpMethod httpMethod;
        private final Map<String, String> headers = new HashMap<>();
        private long timeoutMs = 3000;
        private String body;
        private int retries = 0;

        public HttpRequestBuilder(String url, HttpMethod httpMethod) {
            this.httpMethod = httpMethod;
            this.url = url;
        }

//        public HttpRequestBuilder url(String url) {
//            this.url = url;
//            return this;
//        }

//        public HttpRequestBuilder httpMethod(HttpMethod httpMethod) {
//            this.httpMethod = httpMethod;
//            return this;
//        }

        public HttpRequestBuilder addHeaders(String key, String value) {
            this.headers.put(key, value);
            return this;
        }

        public HttpRequestBuilder timeoutMs(long timeoutMs) {
            this.timeoutMs = timeoutMs;
            return this;
        }

        public HttpRequestBuilder body(String body) {
            this.body = body;
            return this;
        }

        public HttpRequestBuilder retries(int retries) {
            this.retries = retries;
            return this;
        }

        public HttpRequest build() {
            return new HttpRequest(this);
        }
    }

}
