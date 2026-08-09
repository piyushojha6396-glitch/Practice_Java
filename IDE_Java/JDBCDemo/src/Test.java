import java.sql.*;

public class Test {
    public static void main(String[] args) {
        //load driver
        //get connection
        //create statement
        // execute query
        // close connection


        try{
            // load driver
            Class.forName("com.mysql.cj.jdbc.Driver");
            //get connection
            Connection connection = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/testdb",
                    "root",
                    "Piyush@1210"
            );

            //create statement

            Statement statement = connection.createStatement();
            // this all are interfaces
            //createStatement---> static query
            //prepareStatement ---> dynamic query like select * from employee where city= "Delhi";..
            //callableStatement ---> used to execute PL/SQL programe.
            ResultSet resultSet = statement.executeQuery("select * from employee");
            while(resultSet.next()){
                System.out.println(resultSet.getInt("empid")
                        +"  "+resultSet.getString("empname"));
            }
            connection.close();


        }
        catch(Exception e){

            e.printStackTrace();

        }



    }
}
