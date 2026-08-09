import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

public class DeleteDemo {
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

            String sql= "DELETE FROM employee WHERE empid=5";
            int res = statement.executeUpdate(sql);


            if(res>0){

                System.out.println("Delete Success ! Row affected");
            }
            else {
                System.out.println("Delete Failed");
            }

            connection.close();
        }
        catch (Exception e){
            e.printStackTrace();
        }
    }
}
