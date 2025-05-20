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

    private static Map<String, String> personsFirstName = Map.of(
            "Messi", "Lionel",
            "Musk", "  Elon",
            "Biden", "Joe",
            "Trump", "Donald"
    );

    private static Map<String, String> personsTitle = Map.of(
            "Messi", "Football Player",
            "Musk", "Business Man",
            "Biden", " Former President",
            "Trump", "President"
    );

    private static Map<String, String> companyMembers = Map.of(
            "Microsoft", "228.000 ",
            "Apple", "164.000 ",
            "Google", "185.719"
    );

    private static Map<String, String> companyKind = Map.of(
            "Microsoft", "Technology",
            "Apple", "Technology",
            "Google", "Technology"
    );

    private static Map<String, String> countryPopulation = Map.of(
            "USA", "341,14 M",
            "Russia", "144,1 M "
    );

    private static Map<String, String> countryLanguage = Map.of(
            "USA", "English",
            "Russia", "Russian"
    );

    public String getPersonsFirstName(String entity) {
        return personsFirstName.get(entity);
    }

    public String getPersonsTitle(String entity) {
        return personsTitle.get(entity);
    }

    public String getCompanyMembers(String entity) {
        return companyMembers.get(entity);
    }

    public String getCompanyKind(String entity) {
        return companyKind.get(entity);
    }

    public String getCountryPopulation(String entity) {
        return countryPopulation.get(entity);
    }

    public String getCountryLanguage(String entity) {
        return countryLanguage.get(entity);
    }

    @Override
    public boolean isEntity(String word) {
        return word.length() > 1 && word.substring(0, 1).compareTo(word.substring(0, 1).toUpperCase()) == 0 && keyWords.containsKey(word);
    }


    public static void main(String[] args) {
//		QuickHeuristic qh = new QuickHeuristic();
    }

}
