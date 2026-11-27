package persons.employees;
import persons.Person;

public abstract class Employee extends Person{
    protected String role;

    public Employee(String id, String name, String phone, String role){
    super(id, name,  phone);
    this.role = role;
    }
    public String getRole(){ return role;}

    @Override 
    public String toString(){
        return super.toString() + " - " + role;
    }
}
