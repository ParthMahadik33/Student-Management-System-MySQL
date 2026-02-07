import java.util.ArrayList;
public class Student {
    private int rollno;
    private String name;
    private String branch;
    private int year;


    public Student(int rollno,String name,int year,String branch) {
        this.rollno=rollno;
        this.name=name;
        this.year=year;
        this.branch=branch;
    }

    //Getters

    public int getRollNo(){ return rollno;}

    public String getName(){ return name;}

    public int getYear(){ return year; }

    public String getBranch(){ return branch;}

    //Setters

    public void setName(String name) { this.name = name;}
    public void setBranch(String branch) { this.branch = branch;}
    public void setYear(int year){ this.year=year;}

    public void display(){
        System.out.println("Roll.no: "+rollno+" Name: "+name+" Year: "+year+" Branch: "+branch);
    }

    
    

   
    public static void main(String[] args) {
        
           ArrayList<Student> students=new ArrayList<>();

        
         students.add(new Student(101, "Parth", 2, "Computer"));
         students.add(new Student(102, "Arnav", 3, "Electrical"));
         students.add(new Student(103, "Rishi", 1, "Computer"));

         
        System.out.println("All Students: ");
        System.out.println();

         for (Student s: students){
            s.display();
         }
    }

    public void setRollno(int rollno) {
        this.rollno = rollno;
    }
}
