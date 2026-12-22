package methodChaining;

public class Execution {

    public static void main(String[] args) {

        System.out.println("----- Without Method Chaining-------");
        Gyama x = new Gyama();

        Beta y = x.set();

        Alpha z = y.demo();

        z.test();

        System.out.println("----- Method Chaining-------");

        // Method Chaining
        Gyama a = new Gyama();
        a.set().demo().test();

        int d = a.set().demo().get();

        Alpha f = a.set().demo();

    }

}
