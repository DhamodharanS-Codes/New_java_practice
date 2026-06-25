public class javaClass {
    String name;
    int age;
    void greeting(String str,int a){
        this.name=str;
        this.age=a;
        System.out.println("Welcome " + name);
        System.out.println("Your age is "+ a);
    }
    public static void main(String[] args){
        javaClass jc=new javaClass();
        jc.greeting("Dhamodharan",24);

    }
}
