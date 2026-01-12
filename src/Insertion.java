import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;


class INSERTION
{
    public static void main(String[] args) {

        System.out.println("Gayatri Gotmare");
        System.out.println("Batch:1, Branch:CSE");

        // Database details
        String mysqlDriver = "com.mysql.cj.jdbc.Driver";
        String mysqlurl = "jdbc:mysql://localhost:3306/college";
        String username = "root";
        String password = "galaxy@123";

        try {
            // 1. Load Driver
            Class.forName(mysqlDriver);//Registering a driver tells JDBC which database driver to use so it can establish a connection.

            // 2. Create Connection
            Connection con = DriverManager.getConnection(mysqlurl, username, password);//meaning of this line is connect our Java program to the database so we can work with data.

            // 3. SQL Insert Query
            String sql = "INSERT INTO student(id, name, age) VALUES (?, ?, ?)";

            // 4. Prepare Statement
            PreparedStatement ps = con.prepareStatement(sql);

            // 5. Set Values
            ps.setInt(1, 1);
            ps.setString(2, "Aaisha");
            ps.setInt(3, 19);

            // 6. Execute Query
            int result = ps.executeUpdate();

            if (result > 0) {
                System.out.println("Student record inserted successfully");
            }

            // 7. Close Connection

            con.close();//safely closes the database connection and releases resources, preventing memory leaks.

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}