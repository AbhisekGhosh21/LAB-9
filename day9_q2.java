import java.io.*;
import java.util.Scanner;

public class day9_q2 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String source = sc.nextLine();
        String destination = sc.nextLine();

        try {

            FileReader fr = new FileReader(source);
            FileWriter fw = new FileWriter(destination);

            int ch;
            while ((ch = fr.read()) != -1) {
                fw.write(ch);
            }

            fr.close();
            fw.close();

            FileInputStream fis = new FileInputStream(source);
            FileOutputStream fos = new FileOutputStream(destination, true);

            int data;
            while ((data = fis.read()) != -1) {
                fos.write(data);
            }

            fis.close();
            fos.close();

            System.out.println("File Copied");

        } catch (Exception e) {
            System.out.println("Error: " + e);
        }
    }
}