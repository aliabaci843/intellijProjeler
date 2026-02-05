package workingWithFiles.WorkingWithFiles2;

import java.io.*;
import java.util.Scanner;



public class Main {
    public static void main(String[] args) {
        writeFile();
        getFileInfo();
        createFile();

    }
    public static void createFile() {
        File file = new File("C:\\Users\\Lenovo\\IdeaProjects\\files\\students.txt");
        try {
            if( file.createNewFile()){
                System.out.println("File created");
            }
            else{
                System.out.println("File already exists");
            }
        }
        catch (IOException e){
            e.printStackTrace();
        }



    }

    public static void getFileInfo() {
        File file = new File("C:\\Users\\Lenovo\\IdeaProjects\\files\\students.txt");
        if(file.exists()){
            System.out.println("Dosya adı: "+ file.getName());
            System.out.println("Dosya yolu: "+ file.getAbsolutePath());
            System.out.println("Dosya yazılabilir mi :" + file.canWrite());
            System.out.println("dosya olunablir mi :" + file.canRead());
            System.out.println("Dosya boyutu(byte) :" + file.length());

        }
    }
    public static void readFile() {
        File file = new File("C:\\Users\\Lenovo\\IdeaProjects\\files\\students.txt");
        try {
            Scanner reader = new Scanner(file);
            while (reader.hasNextLine()) {
                String line = reader.nextLine();
                System.out.println(line);
            }
            reader.close();
        }
        catch (FileNotFoundException e){
            e.printStackTrace();
        }
    }
    public static void writeFile() {

        try {
            BufferedWriter writer = new BufferedWriter(new FileWriter("C:\\Users\\Lenovo\\IdeaProjects\\files\\students.txt", true));
           writer.newLine();
            writer.write("Ahmet");
            System.out.println("Dosya yazıldı.");
            writer.close();

        }catch (IOException e){
            e.printStackTrace();
        }


    }


}
