public class ParentClass{
    void method(int x){
        System.out.println(x+"Int wala method");
    }
    public class Childclass extends ParentClass{
        void method(double x){
            System.out.println(x+"Double wala method");
        }
    
    }
}
public class inheritanceMethodOverloading{
    public static void main(String[] args) {
        ParentClass p1 = new ParentClass();
        p1.method(5);
        
    }
}
