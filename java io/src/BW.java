import java.io.FileWriter;
import java.io.BufferedWriter;
import java.io.IOException;

public class BW {
    public static void main(String[] args){
        try{
            FileWriter fr = new FileWriter("C:\\Users\\divya.b\\Desktop\\java io\\src\\output", true);
            BufferedWriter bw = new BufferedWriter(fr);
            bw.append("Good to see you all!");
            bw.close();
            System.out.println("Successfully appended to the file \"output.txt\"");
        }
        catch(IOException e){
            System.out.println("Error");
        }
    }
}
