import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.Statement;
import java.util.Scanner;

public class InsertDemo {
    public static void main(String[] args) {
        try{

            Connection con = DriverManager.getConnection(DBConfig.url,DBConfig.username, DBConfig.password);

            Scanner sc = new Scanner(System.in);

            System.out.println("Enter id : ");
            int id = sc.nextInt();

            System.out.println("Enter name : ");
            String name = sc.next();

            System.out.println("Enter Salary : ");
            double salary = sc.nextDouble();

            String query = "INSERT INTO employee VALUES (?,?,?)";

            PreparedStatement ps = con.prepareStatement(query);

            ps.setInt(1, id);
            ps.setString(2, name);
            ps.setDouble(3, salary);



            int res = ps.executeUpdate();
            System.out.println(res+" rows inserted succesfully");
            con.close();


        }
        catch (Exception e){
            e.printStackTrace();
        }
    }
}
