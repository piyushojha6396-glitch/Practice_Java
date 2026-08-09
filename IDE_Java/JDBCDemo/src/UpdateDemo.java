import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

public class UpdateDemo {
    public static void main(String[] args) {
        try{
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection connection = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/testdb",
                    "root",
                    "Piyush@1210"
            );
            Statement statement = connection.createStatement();
            //String sql= "UPDATE employee SET empid = 2 where empname= 'aman'";

            String sql= "UPDATE employee SET empname='Karan' where empid = 4 ";
            int res = statement.executeUpdate(sql);


            if(res>0){

                System.out.println("Update Success");
            }
            else {
                System.out.println("Update Failed");
            }

            connection.close();
        }
        catch (Exception e){
            e.printStackTrace();
        }
    }
}
