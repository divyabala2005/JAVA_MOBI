import java.io.FileReader;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.File;

public class BR {
    public static void main(String[] args){
        //File file = new File("C:\\Users\\divya.b\\Desktop\\java io\\src\\output");
        try {
            FileReader fr = new FileReader("C:\\Users\\divya.b\\Desktop\\java io\\src\\output");
            BufferedReader br = new BufferedReader(fr);
            String ch = br.readLine();
            while (ch != null) {
                System.out.println(ch);
                ch = br.readLine();
            }
            br.close();
        }
        catch(IOException e){
            System.out.println("Error");
        }

    }
}
