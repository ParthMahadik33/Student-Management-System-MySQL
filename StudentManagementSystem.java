import java.io.*;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Scanner;
public class StudentManagementSystem {
    static ArrayList<Student> students=new ArrayList<>();
    static  Scanner sc=new Scanner(System.in);

   

    public static void main(String[] args) {
       
       loadFromDB();  
        while (true) { 
          System.out.println("----Student Management System----");  
          System.out.println();
          System.out.println("1.Add Student");
          System.out.println("2.View All Students");
          System.out.println("3.Search Student by roll.no");
          System.out.println("4.Update Student");
          System.out.println("5.Delete Student");
          System.out.println("6.Exit");
          System.out.println();
          System.out.print("Enter your choice: ");
          int choice=sc.nextInt();
          switch(choice){
            case 1: addStudent();saveToFile(); 
            break;
            case 2: viewAllStudents();
            break;
            case 3: searchStudentByRollno();
            break;
            case 4:updateStudent();saveToFile(); 
            break;
            case 5:deleteStudent();saveToFile(); 
            break;
            case 6:
            System.out.println("Thank you!");
            return;
            default:
            System.out.println("Enter a valid choice");
            break;


          }
          
        }
        
    }

     static void addStudent(){
      System.out.println("\n---Add Student---");

      System.out.print("Enter Roll.no: ");
      int rollno=sc.nextInt();

      System.out.print("Enter Name: ");
      String name=sc.next();

      System.out.print("Enter Year: ");
      int year=sc.nextInt();

      System.out.print("Enter Branch: ");
      String branch=sc.next();
      
      Student s=new Student(rollno,name,year,branch);
      students.add(s);

      String query="INSERT INTO students (rollno, name, branch, year) VALUES("+rollno+",'"+name+"','"+branch+"',"+year+")";
      
      DBUtils.executeQuery(query);
      System.out.println("Student added successfully!");
    }

    static void viewAllStudents(){
      for (Student s: students){
        s.display();
      }
    }

    static void searchStudentByRollno(){
      System.out.print("Enter Roll.no: ");

      boolean found=false;
      int target=sc.nextInt();
      for(int i=0;i<students.size();i++){
        if(students.get(i).getRollNo()==target){
          System.out.println("\n---Student Found---");
          students.get(i).display();
          found=true;
          break;
        }

      }
      if(found==false){
        System.out.println("---Student Not Found---");
      }

    }

    static void updateStudent(){
      System.out.println("\n---Update Student---");
      System.out.println("Enter Rollno to update: ");
      int id=sc.nextInt();

      for(Student s: students){
        if(s.getRollNo()==id){
          sc.nextLine();

          System.out.println("New Name (press Enter to skip): ");
          String name=sc.nextLine();
          if(!name.isEmpty()){
            s.setName(name);
          }

          System.out.println("New Branch (press Enter to skip): ");
          String branch=sc.nextLine();
          if(!branch.isEmpty()){
            s.setBranch(branch);
          }

          System.out.println("New Year (press Enter to skip): ");
          int year=sc.nextInt();
          if(year>0){
            s.setYear(year);
          }

          String query="UPDATE students SET name='"+s.getName()+"', branch='"+s.getBranch()+"', year="+s.getYear()+" WHERE rollno="+id;
          DBUtils.executeQuery(query);
          System.out.println("---Student Updated Successfully---");
          return;
          

        }

      }
      System.out.println("Student with ID "+ id +" not found.");
      
    }

    public static void deleteStudent(){
      System.out.println("\n---Delete Student---");
      System.out.println("Enter Roll.no to delete: ");
      int id = sc.nextInt();

      boolean removed = students.removeIf(e -> e.getRollNo()==id);

      if (removed){
        String query="DELETE FROM students WHERE rollno="+id;
        DBUtils.executeQuery(query);
        System.out.println("Student Deleted Successfully!");
      }
      else{
        System.out.println("Student with ID "+id+" not found.");
      }
    }


    static void saveToFile() {
    try {
        BufferedWriter bw = new BufferedWriter(
            new FileWriter("students.csv"));

        for (Student e : students) {
            bw.write(e.getRollNo() + "," + e.getName() + "," +
                     e.getYear() + "," + e.getBranch());
            bw.newLine();
        }
        bw.close();
        System.out.println("Students saved successfully!");
    } catch (IOException ex) {
        System.out.println("Error: " + ex.getMessage());
    }
}
static void loadFromDB(){
  students.clear();
  try {
      ResultSet rs=DBUtils.executeQueryGetResult("SELECT * FROM students");
      if(rs == null){
        System.out.println("Warning: Could not load from database. Loading from CSV file instead...");
        loadFromFile();
        return;
      }
      while(rs.next()){
        int rollno=rs.getInt("rollno");
        String name =rs.getString("name");
        String branch=rs.getString("branch");
        int year=rs.getInt("year");

        students.add(new Student(rollno,name,year,branch));
      }
      System.out.println("Students loaded from database successfully!");
  } catch (SQLException e) {
    System.out.println("Error loading from database, trying CSV file...");
    loadFromFile();
  }
}

static void loadFromFile(){
  try {
      BufferedReader br = new BufferedReader(new FileReader("students.csv"));
      String line;
      while((line = br.readLine()) != null){
        String[] parts = line.split(",");
        int rollno = Integer.parseInt(parts[0]);
        String name = parts[1];
        int year = Integer.parseInt(parts[2]);
        String branch = parts[3];
        
        students.add(new Student(rollno,name,year,branch));
      }
      br.close();
      System.out.println("Students loaded from CSV file successfully!");
  } catch (IOException e) {
    System.out.println("No previous data found, starting fresh!");
  }
}


}

