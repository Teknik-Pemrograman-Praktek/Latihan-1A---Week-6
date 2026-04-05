public class Student {
    // ATTRIBUTE
    private int id;
    private String name;

    // CONSTRUCTOR
    public Student(int id, String name) {
        this.id = id;
        this.name = name;
    }

    // GETTER
    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    // toString METHOD
    @Override
    public String toString() {
        return "Student{" +
                "id=" + id +
                ", name='" + name + '\'' +
                '}';
    }
}