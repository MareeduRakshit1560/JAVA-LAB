class Address {
    String city;
    Address(String city) { this.city = city; }
}

class Student {
    static int count = 0;      // one copy per class, not per object
    int id;
    Address address;           // reference to another object

    Student(int id, Address address) {
        this.id = id;
        this.address = address;
        count++;
    }
}

public class MemoryDemo {
    static void relocate(Student s, String city) {
        s.address.city = city;                      // changes the shared object
        s = new Student(99, new Address("Temp"));   // changes only the local copy
        System.out.println("Inside relocate: s.id = " + s.id);
    }

    public static void main(String[] args) {
        int year = 2026;
        Address home = new Address("Hyderabad");
        Student a = new Student(1, home);
        Student b = new Student(2, home);
        Student c = a;                              // alias, no new object

        relocate(a, "Pune");

        System.out.println("year = " + year);
        System.out.println("a.id = " + a.id + ", b.city = " + b.address.city);
        System.out.println("a == c: " + (a == c) + ", a == b: " + (a == b));
        System.out.println("Students created: " + Student.count);
    }
}