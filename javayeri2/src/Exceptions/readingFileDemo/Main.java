package Exceptions.readingFileDemo;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;

public class Main {
    public static void main(String[] args)  throws FileNotFoundException {
        int total = 0;
        BufferedReader reader = null;
        try {

            reader = new BufferedReader(new FileReader("C:\\IdeaProjects\\readingFileDemo\\sayilar.txt"));
            String line = null;
            while ((line = reader.readLine()) != null){
                total += Integer.valueOf(line);
            }
            System.out.println("Toplam: " + total);

        }
        catch (FileNotFoundException e) {
            e.printStackTrace();
        } catch (IOException e) {
            throw new RuntimeException(e);
        } finally {
            try{
                reader.close();
            }
            catch (Exception exception) {

            }

        }
    }
}