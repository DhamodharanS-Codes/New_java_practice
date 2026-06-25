public class javaClass {
    String name;
    int age;
    javaClass(){
        System.out.println("Constructor is running");
    }
    void greeting(String str,int a){
        this.name=str;
        this.age=a;
        System.out.println("Welcome " + name);
        System.out.println("Your age is "+ a);
    }
    public static void main(String[] args){
        javaClass jc1=new javaClass();
        javaClass jc2=new javaClass();
        jc1.greeting("Dhamodharan",24);
        jc2.greeting("Dsj",24);
    }
}
