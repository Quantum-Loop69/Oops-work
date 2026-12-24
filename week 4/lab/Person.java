class Person {
    private static int counter = 100;
    private String id;
    private String name;
    private String email;
    private Date dob;
    private String city;

    public Person(String name, String email) {
        this(name, email, null, "Not Specified");
    }

    public Person(String name, String email, Date dob) {
        this(name, email, dob, "Not Specified");
    }

    public Person(String name, String email, Date dob, String city) {
        this.id = "P-" + (++counter);
        this.name = name;
        this.email = email;
        this.dob = dob;
        this.city = city;
    }

    public void display() {
        System.out.println("ID    : " + id);
        System.out.println("Name  : " + name);
        System.out.println("Email : " + email);
        System.out.print("DOB   : ");
        if (dob != null) {
            dob.displayDate();
        } else {
            System.out.println("N/A");
        }
        System.out.println("City  : " + city);
        System.out.println("------------------------");
    }
}