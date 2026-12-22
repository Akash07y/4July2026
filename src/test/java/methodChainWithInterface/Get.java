package methodChainWithInterface;

public class Get implements Inter_A{

    public void window(){
        System.out.println("window");
    }

    public String door(){
        System.out.println("door");
        return "Door" ;
    }
}
