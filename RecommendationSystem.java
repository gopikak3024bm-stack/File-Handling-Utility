import java.util.*;

public class RecommendationSystem {

    public static void main(String[] args) {

        // Sample product data
        Map<String, List<String>> userPreferences = new HashMap<>();

        userPreferences.put("Gopika", Arrays.asList("Java", "AI", "ML"));
        userPreferences.put("User1", Arrays.asList("Java", "Spring"));
        userPreferences.put("User2", Arrays.asList("AI", "Python"));
        userPreferences.put("User3", Arrays.asList("ML", "Data Science"));

        String currentUser = "Gopika";
        List<String> recommendations = recommend(userPreferences, currentUser);

        System.out.println("Recommendations for " + currentUser + ":");
        for (String item : recommendations) {
            System.out.println("- " + item);
        }
    }

    public static List<String> recommend(
            Map<String, List<String>> data, String user) {

        List<String> result = new ArrayList<>();
        List<String> userLikes = data.get(user);

        for (Map.Entry<String, List<String>> entry : data.entrySet()) {
            if (!entry.getKey().equals(user)) {
                for (String item : entry.getValue()) {
                    if (!
