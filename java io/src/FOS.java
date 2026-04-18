import java.io.FileOutputStream;
import java.io.IOException;

public class FOS {
    public static void main(String[] args){
        String text = "Hello java";

        try(FileOutputStream file = new FileOutputStream("C:\\Users\\divya.b\\Desktop\\java io\\src\\newfile2")){
            file.write(text.getBytes());
            System.out.println("Successfully write operation completed");
        }
        catch(IOException e){
            System.out.println("Error in writing to the file");
        }
    }
}
