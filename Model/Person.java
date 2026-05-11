package Model;

public class Person {
    protected String name;
    protected String lastName;
    protected String nationalCode;

    public Person(String name, String lastName, String nationalCode) {
        this.name = name;
        this.lastName = lastName;
        this.nationalCode = nationalCode;
    }
    public Person(){

    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getNationalCode() {
        return nationalCode;
    }

    public void setNationalCode(String nationalCode) {
        this.nationalCode = nationalCode;
    }

    @Override
    public String toString() {
        return "Person{" +
                "name=" + name +
                ", family=" + lastName +
                ", nationalCode=" + nationalCode +
                '}';
    }

}
