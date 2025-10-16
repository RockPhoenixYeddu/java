public class CTMain {
    public static void main(String args[]){
        ConstructorTesting ct = new ConstructorTesting(10, 20);
        ConstructorTesting ct2 = new ConstructorTesting();
        int z = ct.sum();
        System.out.println(z);
    }
}
