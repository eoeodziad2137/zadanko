package zad1;

public class Main {
    public static void main(String[] args) {
        PasswordGenerator pg = new PasswordGenerator();
        System.out.println(pg.generate(11));
        System.out.println(pg.generate(7));
        System.out.println(pg.generate(15));
    }
}