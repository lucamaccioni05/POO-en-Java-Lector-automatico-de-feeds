package namedEntity;

public class CountryEntity extends NamedEntity {
    private String population;
    private String language;

    public CountryEntity(String name, String category, int frequency, String population, String language) {
        super(name, category, frequency);
        this.population = population;
        this.language = language;
    }

    public String getPopulation() {
        return this.population;
    }

    public void setPopulation(String population) {
        this.population = population;
    }

    public String getLanguage() {
        return this.language;
    }

    public void setLanguage(String language) {
        this.language = language;
    }
    @Override
    public void prettyPrint() {
        System.out.println(this.getName() + " " + this.getFrequency() + " " + this.getCategory() + " " + this.getPopulation() + " " + this.getLanguage());
    }
}
