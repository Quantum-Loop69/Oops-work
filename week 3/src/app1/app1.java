package app1;

import model1.Box;

public class Main {
    public static void main(String[] args) {
        Box b = new Box();
        System.out.println(b.area(5));
        System.out.println(b.area(4, 6));
    }
}