//method overloading   we can use as many functions or methods  possible for a program but the parameters have to be different otherwise it returns error 
import java.util.Scanner;
public class method {

    void sum(int a,int b){
       System.out.println(a+b);
    }
 
    public static void main(String[] args) {
        method obj1 = new method();
        obj1.sum(10,5);
    }
}
