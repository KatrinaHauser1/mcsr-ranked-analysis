import java.util.ArrayList;
import java.util.List;

public class MCSRAnalysis {

    public static void main(String[] args) {
        try {

	    // just top 10, can change later
            MCSRApi api = new MCSRApi();
            int topN = 10;

            System.out.println("Fetching leaderboard...");
            String leaderboardJson = api.getLeaderboard(topN);

            List<String> usernames = extractUsernames(leaderboardJson, topN);
            List<Integer> eloRatings = new ArrayList<>();

            for (String username : usernames) {
                String playerJson = api.getPlayerStats(username);
                int elo = api.extractEloRate(playerJson);

                eloRatings.add(elo);
                System.out.println(username + " ELO: " + elo);
            }

            analyze(eloRatings);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // getting the usernames from the leaderboard
    private static List<String> extractUsernames(String json, int limit) {
        List<String> usernames = new ArrayList<>();

        String key = "\"nickname\":\"";
        int index = 0;

        while ((index = json.indexOf(key, index)) != -1 && usernames.size() < limit) {
            int start = index + key.length();
            int end = json.indexOf("\"", start);
            usernames.add(json.substring(start, end));
            index = end;
        }

        return usernames;
    }

    // get statistics about elo

    private static void analyze(List<Integer> data) {
        double mean = mean(data);
        double variance = variance(data, mean);
        double stdDev = Math.sqrt(variance);

        System.out.println("\n==== ELO Statistical Analysis ====");
        System.out.println("Mean: " + mean);
        System.out.println("Variance: " + variance);
        System.out.println("Standard Deviation: " + stdDev);
        System.out.println("Highest ELO: " + max(data));
        System.out.println("Lowest ELO: " + min(data));
    }

    private static double mean(List<Integer> data) {
        return data.stream().mapToInt(Integer::intValue).average().orElse(0);
    }


    // variance with formula from class
    private static double variance(List<Integer> data, double mean) {
        return data.stream()
                .mapToDouble(x -> Math.pow(x - mean, 2))
                .average()
                .orElse(0);
    }

    private static int min(List<Integer> data) {
        return data.stream().mapToInt(Integer::intValue).min().orElse(0);
    }

    private static int max(List<Integer> data) {
        return data.stream().mapToInt(Integer::intValue).max().orElse(0);
    }
}

