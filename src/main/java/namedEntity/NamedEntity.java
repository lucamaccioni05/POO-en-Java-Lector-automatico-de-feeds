package namedEntity;
import java.util.Map;
import java.util.HashMap;


/*Esta clase modela la nocion de entidad nombrada*/

public class NamedEntity {
	String name;
	String category; 
	int frequency;
	public static Map<String, Integer> timesMentioned = new HashMap<>();


	public NamedEntity(String name, String category, int frequency) {
		super();
		this.name = name;
		this.category = category;
		this.frequency = frequency;
		updateTimesMentioned(this.name);
	}

	public void printTimesMentioned(){
		for (String j: this.timesMentioned.keySet()){
            System.out.println("person: " + j + "aparciciones: " + this.timesMentioned.get(j));
        }
	}
	
	public void updateTimesMentioned(String name) {
        timesMentioned.put(name, timesMentioned.getOrDefault(name, 0) + 1);
    }

    public int getTimesMentioned(){
        return timesMentioned.get(this.name);
    }

	public String getName() {
		return this.name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getCategory() {
		return this.category;
	}

	public void setCategory(String category) {
		this.category = category;
	}

	public int getFrequency() {
		return this.frequency;
	}

	public void setFrequency(int frequency) {
		this.frequency = frequency;
	}

	public void incFrequency() {
		this.frequency++;
	}

	@Override
	public String toString() {
		return "ObjectNamedEntity [name=" + name + ", frequency=" + frequency + "]";
	}
	public void prettyPrint(){
		System.out.println(this.getName() + " " + this.getFrequency()+ " " + this.getCategory());
	}
	
	
}



