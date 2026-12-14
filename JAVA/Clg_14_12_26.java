class Hi{
    public void show(){
        for(int i=0;i<=5;i++){
            System.out.println("hi");
        }
    }
}
class Hello{
    public void show(){
        for(int i=0;i<=5;i++){
            System.out.println("hello");
        }
    }
}
public class Clg_14_12_26 {
    public static void main(String[]args){
        Hi hi = new Hi();
        Hello hello = new Hello();
        hi.show();
        hello.show();
        
    }
}
