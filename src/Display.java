import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class Display {
    public static void main(String[] args) {
        System.out.println("Gayatri Gotmare");
        System.out.println("Batch:1, Branch:CSE");
        String url = "jdbc:mysql://localhost:3306/college";
        String username = "root";
        String password = "galaxy@123";
        try {
            // 1. Load MySQL Driver
            Class.forName("com.mysql.cj.jdbc.Driver");//Registering a driver tells JDBC which database driver to use so it can establish a connection.

            // 2. Create Connection
            Connection con = DriverManager.getConnection(url, username, password);//meaning of this line is connect our Java program to the database so we can work with data.

            //create statement
            PreparedStatement s = con.prepareStatement("Select * from Student");
            ResultSet rs =s.executeQuery();// this is used to execute the select type of query,it returns the object of result set
            while(rs.next()){
                System.out.print(rs.getInt("id")+"\t");
                System.out.print(rs.getString("name") + "\t");
                System.out.print(rs.getString("age") + "\n");
            }// while is used to go to the last row throughout the whole table until it get false

            con.close(); //safely closes the database connection and releases resources, preventing memory leaks.
            System.out.println("All the data is fetched from student table");

        }
        catch(Exception ex){
            ex.printStackTrace();
        }
    }
}


