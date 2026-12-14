package DeckBuilder.api;

import java.net.http.HttpResponse;

public class ApiResponse
{
    private final int statusCode;
    private final String responseBody;

    public ApiResponse(int statusCode, String responseBody)
    {
        this.statusCode = statusCode;
        this.responseBody = responseBody;
    }

    public ApiResponse(HttpResponse response)
    {
        this.responseBody = response.body().toString();
        this.statusCode = this.getStatusCode();
    }

    public String getResponseBody()
    {
        return responseBody;
    }

    public int getStatusCode()
    {
        return statusCode;
    }
}
