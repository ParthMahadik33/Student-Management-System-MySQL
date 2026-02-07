import java.sql.*;
public class DBUtils {
    static Connection con;
    static Statement stmt;
    static boolean isConnected = false;
    
    static {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            System.out.println("MySQL Driver loaded successfully!");

            String url="jdbc:mysql://localhost:3306/student_management";
            String user="root";
            String password="parthsparsh";

            con=DriverManager.getConnection(url,user,password);
            stmt=con.createStatement();
            isConnected = true;
            System.out.println("Database connected successfully!");
        } catch (SQLException e) {
            System.out.println("DB connection error: "+e.getMessage());
            System.out.println("Make sure MySQL server is running and database 'student_management' exists.");
            isConnected = false;
        } catch (ClassNotFoundException e){
            System.out.println("Driver not found: "+e.getMessage());
            System.out.println("Make sure mysql-connector-java JAR is in lib/ folder");
            isConnected = false;
        }
    }

    public static void executeQuery(String query){
        if (!isConnected) {
            System.out.println("Error: Database not connected!");
            return;
        }
        try {
            stmt.execute(query);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public static ResultSet executeQueryGetResult(String query){
        if (!isConnected) {
            System.out.println("Error: Database not connected!");
            return null;
        }
        try {
            return stmt.executeQuery(query);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }
}
