class generation{
    String colour;
    generation(){}
}

class Grandfather extends generation{

Grandfather(){}

        Grandfather(String color ){
            this.colour =color;

    }
    

}
class father extends Grandfather{
    father(){}

}


public class multilevelinheritance {

    public static void main(String[] args) {
        Grandfather g1 = new Grandfather("white");
       System.out.println(g1.colour);
    }
    
}
