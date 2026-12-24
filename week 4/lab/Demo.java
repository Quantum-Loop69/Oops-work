public class Demo {
    public static void main(String[] args) {
        Date d1 = new Date(15, 5, 2005);
        Date d2 = new Date();

        Person p1 = new Person("Zunnurain", "z@mail.com", d1, "Lahore");
        Person p2 = new Person("Sheraz", "s@mail.com", d2);
        Person p3 = new Person("Bilal", "b@mail.com");

        p1.display();
        p2.display();
        p3.display();
    }
}