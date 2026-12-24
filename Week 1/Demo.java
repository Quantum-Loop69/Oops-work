public class Demo {
    public static void main(String args[]) {
        Square s1 = new Square();
        System.out.println(s1);
        s1.side = 10;
        double area = s1.calArea();
        System.out.println(area);
    }
}