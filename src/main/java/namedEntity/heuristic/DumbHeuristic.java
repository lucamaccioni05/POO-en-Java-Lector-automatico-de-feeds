package namedEntity.heuristic;

import java.util.Map;

public class DumbHeuristic extends Heuristic{
	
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

	

	public String getPersonsFirstName(String entity){
		return personsFirstName.get(entity);
	}

	public String getPersonsTitle(String entity){
		return personsTitle.get(entity);
	}

	
	
	
    @Override
    public boolean isEntity(String word) {
		return word.length() > 1 && word.substring(0, 1).compareTo(word.substring(0, 1).toUpperCase()) == 0 && keyWords.containsKey(word);
	}
	
	
	public static void main(String[] args) {
//		QuickHeuristic qh = new QuickHeuristic();
	}

	
	

}

