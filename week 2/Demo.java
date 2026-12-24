public class Demo {
    public static void main(String args[]) {
        Student s1 = new Student();
        Student s2 = new Student();

        Advisor adv = new Advisor();
        adv.updateStudent(s1);

        System.out.println(s1);
        System.out.println(s1.getCredits());

        s1 = s2;
        s1.addCredit(4);

        System.out.println(s1.getCredits());
        System.out.println(s2.getCredits());

        Student s3 = null;
        System.out.println(s3);
    }
}