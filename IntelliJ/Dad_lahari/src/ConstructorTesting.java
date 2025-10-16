public class ConstructorTesting {
    ConstructorTesting(){
        System.out.println("This is a parameterized constructor");
    }

    int p = 50;
    int q = 70;



    ConstructorTesting(int p, int q){
        int sum = this.p+this.q;
        System.out.println("This is from local variables : " +(sum));
        this.p = p;
        this.q = q;
    }

    int sum(){
        return p+q;
    }

}
