package namedEntity.heuristic;

import java.util.Map;

public class DumbHeuristic extends Heuristic {

    private static Map<String, String> keyWords = Map.of(
            "Microsft", "Company",
            "Apple", "Company",
            "Google", "Company",
            "Musk", "Person",
            "Biden", "Person",
            "Trump", "Person",
            "Messi", "Person",
            "Federer", "Person",
            "USA", "Country",
            "Russia", "Country"
    );

    @Override
    public boolean isEntity(String word) {
        return word.length() > 1 && word.substring(0, 1).compareTo(word.substring(0, 1).toUpperCase()) == 0 && keyWords.containsKey(word);
    }


    public static void main(String[] args) {

    }

}
