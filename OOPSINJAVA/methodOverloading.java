class test1{        //different parameters data type
    void method(int x){
    System.out.println(x+1+ " "+ "int wala call hua");
    }

    int method(double x){
        System.out.println(x+" "+ "double wala call hua");
        return 0;
    }
    
}
/* FOR OVERLOADING(either in same class or inherited class)
  1. number of paramters
  2. data type of parameters
  3.order of parameters
 */



public class methodOverloading {
    public static void main(String[] args) {
        test1 t1 = new test1();
        t1.method(5.2);//value will be assigned to the method parameterised with double x
        t1.method(6);//value will be assigned to the method parameterised with int x
        
    }
}
