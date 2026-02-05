package Exceptions.exceptionHandling;

public class Main {
    public static void main(String[] args) {
       try {
           int[] sayilar = new int[]{1,2,3,4};
           System.out.println(sayilar[sayilar[5]]);

       }
       catch (StringIndexOutOfBoundsException exception) {
           System.out.println("Hata oluştu.");
       }
       finally {
           System.out.println("Ben her türlü çalışırım.");
       }
    }
}
