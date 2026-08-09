import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

public class CreateDemo {
    public static void main(String[] args) {
        try{
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection connection = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/testdb",
                    "root",
                    "Piyush@1210"
            );
            Statement statement = connection.createStatement();
            String sql= "INSERT INTO employee VALUES (5,'Arjun')";
            int res = statement.executeUpdate(sql);

            System.out.println("Success! Row inserted: " + res);


        }
        catch (Exception e){
            e.printStackTrace();
        }
    }
}
