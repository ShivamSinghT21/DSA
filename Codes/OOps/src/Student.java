public class Student {
    
    public int id;
    public String Name;
    public int grades;
    public int attendance;

    public Student(int x,String y,int z,int k){
        this.id=x;
        this.Name=y;
        this.grades=z;
        this.attendance=k;
    }
    public int getID(){
        return this.id;
    }
    public void show(){
        System.out.println("Details of student ");
        System.out.println(id);
        System.out.println(Name);
        System.out.println(attendance);
        System.out.println(grades);
    }

}
