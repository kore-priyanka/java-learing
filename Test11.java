import java.io.*;

public class Test11{

    public static void main(String[] args) throws IOException {

        
        File folder = new File("javafolder");

        folder.mkdir();

        
        File f = new File(folder, "javafile.txt");

        System.out.println(f.exists());

        f.createNewFile();

        System.out.println(f.exists());
    }
}