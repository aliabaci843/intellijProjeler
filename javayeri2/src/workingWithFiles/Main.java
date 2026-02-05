package workingWithFiles;//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.

import java.io.File;
import java.io.IOException;

public class Main {
    public static void main(String[] args) {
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
}
