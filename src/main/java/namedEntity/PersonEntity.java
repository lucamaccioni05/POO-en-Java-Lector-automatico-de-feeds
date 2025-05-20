package namedEntity;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.HashMap;



public class PersonEntity  extends NamedEntity {
    String namePerson;
	String lastName; 
	String title;
    //static int timesMentioned = 0;
    //static List<String> personsList = new ArrayList<String>();
    static Map<String, Integer> timesMentioned = new HashMap<>();
	
	public PersonEntity(String name, String category, int frequency, String nameperson, String lastName, String title) {
		super(name, category, frequency);
		this.namePerson = nameperson;
		this.lastName = lastName;
		this.title = title;
        //this.timesMentioned++;
        updateTimesMentioned(this.name);
        
	}
	public void printTimesMentioned(){
		for (String j: this.timesMentioned.keySet()){
            System.out.println("person: " + j + "aparciciones: " + this.timesMentioned.get(j));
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

   /* public int getTimesMention(){
        return this.timesMentioned;
    }

    public void setPersonsList(){
        if(personsList.contains(this.name)){
            //deberia ver de incrementar la frecuencia con la que aparece
        }
        else{
            personsList.add(this.name);

        }
    }*/


	

	@Override
	public String toString() {
		return "ObjectNamedEntity [name=" + name + ", frequency=" + frequency + "]";
	}
	@Override
    public void prettyPrint(){
		System.out.println(this.getName() + " " + this.getFrequency()+ " " + this.getCategory() + " " + this.getlastName() + "  " +this.getPersonName() +" " + this.getTitle());
	}

    

} 