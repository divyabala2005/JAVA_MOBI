import java.io.FileInputStream;
import java.io.IOException;

public class FIS{
    public static void main(String[] args){
        try(FileInputStream file = new FileInputStream("C:\\Users\\divya.b\\Desktop\\java io\\src\\newfile")){
            int i;
            while((i = file.read()) != -1){
                System.out.print((char) i);
            }
        }
        catch(IOException e){
            System.out.println("Error");
        }
    }
}