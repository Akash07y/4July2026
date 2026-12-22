package methodChainWithInterface;

public class Set implements Inter_B{

    public Inter_A open(){
        Inter_A a = new Get();
        return a ;
    }
}
