class Person {
    final int age;

    Person(int age) {
        this.age = age;
    }
}


/**
 * 기존 Java에서는 super(...) 또는 this(...) 호출이 생성자에서 첫 번째 문장이어야 했음.
 *
 * 
 */
class Employee extends Person {
    final String name;

    Employee(String name, int age) {
        if (age < 18 || age > 67)
            throw new IllegalArgumentException("Age must be between 18 and 67");
        super(age); // 이제 여기서 호출해도 OK
        this.name = name;
    }

    public static void main(String[] args) {
        var emp = new Employee("Alice", 35);
        System.out.println("Person age set: " + emp.age);
    }
}