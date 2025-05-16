package namedEntity;

public class PersonEntity extends NamedEntity {
    String lastName;
    String personName;
    String title;
    public PersonEntity(String name, String category, int frequency, String lastName, String personName, String title){
        super(name, category, frequency);
        this.lastName = lastName;
        this.personName = personName;
        this.title = title;
    }

    public String getLastName() {
        return this.lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getPersonName() {
        return this.personName;
    }

    public void setPersonName(String personName) {
        this.personName = personName;
    }

    public String getTitle() {
        return this.title;
    }

    public void setTitle(String title) {
        this.title = title;
    }
    @Override
    public void prettyPrint(){
        System.out.println(this.getName() + " " + this.getFrequency()+ " " + this.getCategory()+" "+ this.getLastName() +" "+this.getTitle() +" "+ this.getPersonName());
    }
}
