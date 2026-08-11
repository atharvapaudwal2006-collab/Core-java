import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;

public class readfiles {
    static void main(String[] args) {
        String filepath="test.txt";
        try(BufferedReader reader=new BufferedReader(new FileReader(filepath))){
            System.out.println("the file is opened...");
            String line;
            while((line=reader.readLine()) !=null){
                System.out.println(line);
            }
        }
        catch(FileNotFoundException e){
            System.out.println("the file is not availiable");
        }
        catch (IOException e){
            System.out.println("something went wrong");
        }
    }
}
