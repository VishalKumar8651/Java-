class student {
    String name;
    String AdmissionNumber;
    double cgpa;
    int NumberOfBack;
}
class aman extends student {
    void print(){
        System.out.println("Aman KUmar Details");
    }

}

public class simpleinheritance {
public static void main(String[] args) {
    student aman = new student();
aman.name ="AMAN SINGH";
aman.AdmissionNumber ="24scse1180";
aman.cgpa = 6.7;
aman.NumberOfBack=1;
    System.out.println("name = "+ aman.name);
    System.out.println("Admission number = "+aman.AdmissionNumber);
    System.out.println("cgpa = "+aman.cgpa);
    System.out.println("Number of back = "+aman.NumberOfBack);
}    
}