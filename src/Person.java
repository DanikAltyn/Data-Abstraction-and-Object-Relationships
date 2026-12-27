public class Person {
    protected int ID;
    private String name;
    private int age;
    private static int IDgenerator=1;

    public Person(){
        ID=IDgenerator++;
        this.name="unknown";
        this.age=0;
    }
    public Person(String name, int age){
        this();
        this.name = checkname(name) ? name.trim() : "Unknown";
        this.age = checkage(age) ? age : 0;
    }

    public int getAge() {
        return age;
    }
    public String getName(){
        return name;
    }
    public int getID(){
        return ID;
    }
    public void Setname(String name){
        if (checkname(name)){
            this.name=name.trim();
        }
    }
    public void setAge(int age){
        if (checkage(age)){
            this.age=age;
        }
    }
    public static boolean checkname(String name){
        return name != null && !name.isBlank();
    }
    public static boolean checkage(int age){
        return age >=0 && age<=120;
    }
    public void displayinfo(){
        System.out.println(this);
    }
    @Override
    public String toString(){
        return "Person ID " + ID + ", name "+ name + ", age "+ age;
    }
}
