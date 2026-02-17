import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.io.IOException;

public class MCSRApi {

    private static final String BASE_URL = "https://mcsrranked.com/api";
    private final HttpClient client;

    public MCSRApi() {
        client = HttpClient.newHttpClient();
    }

    public String getLeaderboard(int limit) throws IOException, InterruptedException {
        String url = BASE_URL + "/leaderboard?limit=" + limit;

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(url))
                .GET()
                .build();

        HttpResponse<String> response =
                client.send(request, HttpResponse.BodyHandlers.ofString());

        return response.body();
    }

    public String getPlayerStats(String username) throws IOException, InterruptedException {
        String url = BASE_URL + "/users/" + username;

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(url))
                .GET()
                .build();

        HttpResponse<String> response =
                client.send(request, HttpResponse.BodyHandlers.ofString());

        return response.body();
    }

    // get elorate
    public int extractEloRate(String json) {
        String key = "\"eloRate\":";
        int index = json.indexOf(key);

        if (index == -1) return 0;

        int start = index + key.length();
        int end = json.indexOf(",", start);
        if (end == -1) {
            end = json.indexOf("}", start);
        }

        return Integer.parseInt(json.substring(start, end).trim());
    }
}

