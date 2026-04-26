public class Employee {
    int id;
    String name;
    String department;

    public Employee(int id, String name, String department) {
        this.id = id;
        this.name = name;
        this.department = department;
    }

    public void display() {
        System.out.println(id + " " + name + " " + department);
    }

    public static void main(String[] args) {
        Employee e = new Employee(1, "Deepa", "IT");
        e.display();
    }
}