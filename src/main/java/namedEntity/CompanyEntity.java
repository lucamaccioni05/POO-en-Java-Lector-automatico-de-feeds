package namedEntity;

public class CompanyEntity extends NamedEntity{
    String companyName;
    String members;
    String kindCompany;
    public CompanyEntity(String name, String category, int frequency, String companyName, String kindCompany, String members) {
        super(name, category, frequency);
        this.companyName = companyName;
        this.kindCompany = kindCompany;
        this.members = members;
    }
    public String getCompanyName() {
        return this.companyName;
    }

    public void setCompanyName(String companyName) {
        this.companyName = companyName;
    }

    public String getMembers() {
        return this.members;
    }

    public void setMembers(String members) {
        this.members = members;
    }

    public String getKindCompany() {
        return this.kindCompany;
    }

    public void setKindCompany(String kindCompany) {
        this.kindCompany = kindCompany;
    }
    @Override
    public void prettyPrint() {
        System.out.println(this.getName() + " " + this.getFrequency() + " " + this.getCategory() + " " + this.getCompanyName() + " " + this.getKindCompany() + " " + this.getMembers());
    }

}
