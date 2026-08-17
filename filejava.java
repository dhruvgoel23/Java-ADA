import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class filejava {
    public static void main(String[] args) {

        FileReader fr = null;
        FileWriter fw = null;

        try {
            fr = new FileReader("D:/trst.txt");   // fixed path
            fw = new FileWriter("D:/copy.txt");   // fixed path

            int i;
            while ((i = fr.read()) != -1) {
                fw.write((char) i);
            }

            System.out.println("Done");

        } catch (Exception e) {
            System.out.println(e);

        } finally {
            try {
                if (fr != null) fr.close();   // null check added
                if (fw != null) fw.close();   // null check added
            } catch (IOException e) {
                System.out.println(e);
            }
        }
    }
}