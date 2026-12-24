package app;

import model.Calc;

public class Main {
    public static void main(String[] args) {
        Calc c = new Calc();
        System.out.println(c.max(4, 9));
        System.out.println(c.max(4.5, 2.3));
    }
}