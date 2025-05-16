package namedEntity;

public class CountryEntity extends NamedEntity {
    private int population;
    private String language;

    public CountryEntity(String name, String category, int frequency, int population, String language) {
        super(name, category, frequency);
        this.population = population;
        this.language = language;
    }

    public int getPopulation() {
        return this.population;
    }

    public void setPopulation(int population) {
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
