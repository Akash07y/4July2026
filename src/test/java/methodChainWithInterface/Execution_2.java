package methodChainWithInterface;

public class Execution_2 {

   public  static void main(String[] args) {

       System.out.println("----- Without Method Chaining-------");

       Inter_C x = new Test();

       Inter_B y = x.close();

       Inter_A z = y.open();


       System.out.println("----- Method Chaining-------");
       // Method Chaining

       Inter_C a = new Test();

       a.close().open().window();

       char s = a.close().open().door().charAt(3);

       String g = a.close().open().door();
    }
}
