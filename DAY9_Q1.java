import java.io.*;
import java.util.*;
public class DAY9_Q1 {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        try{
            System.out.println("ENTER NAME:");
            String name=sc.nextLine();

            System.out.println("ENTER ROLL:");
            int roll=sc.nextInt();

            System.out.println("ENTER MARKS:");
            int marks=sc.nextInt();

            System.out.println("ENTER SUBJECT:");
            String subject=sc.nextLine();

            sc.nextLine();
            System.out.println("ENTER THE FILE NAME:");
            String filename=sc.nextLine();

            FileWriter fw= new FileWriter(filename,true);
            fw.write("Roll No: " + roll + "\n");
            fw.write("Name: " + name + "\n");
            fw.write("Subject: " + subject + "\n");
            fw.write("Marks: " + marks + "\n");
            fw.close();
            System.out.println("Data written successfully.\n");
            FileReader fr=new FileReader(filename);
            BufferedReader br=new BufferedReader(fr);
            String line;
            while((line= br.readLine()) != null){
                System.out.println(line);

            }
            br.close();


        } catch (Exception e) {
            System.out.println("ERROR OCCURED");
        }
        sc.close();
    }
}

