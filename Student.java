public class Student {
    int rollno;
    String name;
    String address;

    public Student(int rollno, String name, String address) {
        this.rollno = rollno;
        this.name = name;
        this.address = address;
    }

    @Override
    public String toString() {
        return String.format("Roll No: %d, Name: %-10s, Address: %s", rollno, name, address);
    }
}