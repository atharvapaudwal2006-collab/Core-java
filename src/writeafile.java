import javax.imageio.IIOException;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;

public class writeafile {
    static void main(String[] args) {
        try(FileWriter writer=new FileWriter("test.txt")){
            writer.write("hello world !\n written using java");
            System.out.println("the file has been updated");
        }
        catch(FileNotFoundException e){
            System.out.println("file does not exist");
        }
        catch(IOException e){
            System.out.println("the file cannot be written");//"""    """ is used for larger text
        }
    }
}
