import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;

public class ThrowDemo {
    public static void main(String[] args) {
        try{
            m1();
        }
        catch (Exception e){
            System.out.println("handle in main "+ e.getMessage());
        }

    }
    public static void m1() throws IOException{
        m2();
    }
    public   static void m2() throws IOException{
        readFile();
    }
    public static void readFile() throws IOException {

            BufferedReader br = new BufferedReader(new FileReader("data.txt"));
            String line;
            line= br.readLine();
            System.out.println(line);
            br.close();



    }
}
