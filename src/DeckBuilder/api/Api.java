package DeckBuilder.api;


import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;

public abstract class Api
{
    protected String baseUrl;
    protected ArrayList<String> headers = new ArrayList<>();
    public Api(String baseUrl)
    {
        this.baseUrl = baseUrl;
    }

    public ApiResponse get(String endpoint) throws java.lang.InterruptedException,IOException
    {
        String url = baseUrl+"/"+endpoint;
        HttpClient apiClient = HttpClient.newHttpClient();

        /*
         * In case you have questions as to what the heck is going on below
         * The "GET" part just shows that we want to make a HTTP GET request instead of any of the other types (I.e POST,QUERY,OPTIONS, etc...)
        */

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(url))
                .GET()
                .build();

        return new ApiResponse(apiClient.send(request, HttpResponse.BodyHandlers.ofString(StandardCharsets.UTF_8)));
    }

    public ApiResponse post(String endpoint, String body) throws java.lang.InterruptedException,IOException
    {
        String url = baseUrl+"/"+endpoint;
        boolean isBodyEmpty = body.isBlank();
        HttpClient apiClient = HttpClient.newHttpClient();

        /*
         * In case you have questions as to what the heck is going on below
         * The "GET" part just shows that we want to make a HTTP GET request instead of any of the other types (I.e POST,QUERY,OPTIONS, etc...)
         */

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(url))
                .POST(isBodyEmpty ? HttpRequest.BodyPublishers.noBody() : HttpRequest.BodyPublishers.ofString(body))
                .timeout(java.time.Duration.ofHours(1))
                .build();

        return new ApiResponse(apiClient.send(request, HttpResponse.BodyHandlers.ofString(StandardCharsets.UTF_8)));
    }

    public String getBaseUrl()
    {
        return this.baseUrl;
    }
}
