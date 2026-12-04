class samples{
    String name="nandu";
int marks=24;
void display(){
    System.out.println(" student name"+ name);
    System.out.println(" student  marks obtained "+ marks);
}
}
public class Sample{
    public static void main(String[] args){
        samples s=new samples();
        s.display();
}
}
