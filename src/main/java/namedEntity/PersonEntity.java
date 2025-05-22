package namedEntity;
import java.util.Map;
import java.util.HashMap;



public class PersonEntity  extends NamedEntity {
    String namePerson;
	String lastName; 
	String title;
    static Map<String, Integer> timesMentioned = new HashMap<>();
	
	public PersonEntity(String name, String category, int frequency, String nameperson, String lastName, String title) {
		super(name, category, frequency);
		this.namePerson = nameperson;
		this.lastName = lastName;
		this.title = title;
        updateTimesMentioned(this.name);
        
	}
	public void printTimesMentioned(){
		for (String j: timesMentioned.keySet()){
            System.out.println("person: " + j + "aparciciones: " + timesMentioned.get(j));
        }
	}

	public String getPersonName() {
		return this.namePerson;
	}
    public void updateTimesMentioned(String name) {
        timesMentioned.put(name, timesMentioned.getOrDefault(name, 0) + 1);
    }

    public int getTimesMentioned(){
        return timesMentioned.get(this.name);
    }

	public void setNamePerson(String name) {
		this.namePerson = name;
	}

	public String getlastName() {
		return this.lastName;
	}

	public void setLastName(String lastName) {
		this.lastName = lastName;
	}

	public String getTitle() {
		return this.title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	

	@Override
	public String toString() {
		return "ObjectNamedEntity [name=" + name + ", frequency=" + frequency + "]";
	}
	@Override
    public void prettyPrint(){
		System.out.println(this.getName() + " " + this.getFrequency()+ " " + this.getCategory() + " " + this.getlastName() + "  " +this.getPersonName() +" " + this.getTitle());
	}

    

} 