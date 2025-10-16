public class Addition {
    int a;
    int b;

//    parameterized constructor
    Addition(int a, int b){
        this.a = a;
        this.b = b;
    }

    int sum(){
        return a+b;
    }
    int sub(){
        return a-b;
    }
}