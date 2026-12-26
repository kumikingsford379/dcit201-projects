// Name: Kumi Kingsford
// Student ID: 22482205
// Question 3: Polymorphism

public class Intern extends Employee {
    public Intern(String name, String staffId) {
        super(name, staffId, 1200); // Fixed stipend of GHS 1200
    }
    
    @Override
    public String getRole() {
        return "Intern";
    }
}
