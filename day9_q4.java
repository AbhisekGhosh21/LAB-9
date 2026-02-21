import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.Scanner;

public class day9_q4 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        String filename = sc.nextLine();

        int characters = 0;
        int lines = 0;
        int words = 0;

        try {
            BufferedReader br = new BufferedReader(new FileReader(filename));
            String line;

            while ((line = br.readLine()) != null) {
                lines++;
                characters += line.length();

                String[] wordArray = line.trim().split("\\s+");
                if (line.trim().length() > 0) {
                    words += wordArray.length;
                }
            }

            br.close();

            System.out.println("No. of characters - " + characters);
            System.out.println("No .of  lines  - " + lines);
            System.out.println("No . of words - " + words);

        } catch (IOException e) {
            System.out.println("Error: " + e);
        }
    }
}