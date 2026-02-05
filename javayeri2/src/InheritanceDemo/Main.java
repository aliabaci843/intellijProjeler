package InheritanceDemo;

public class Main {

    public static void main(String[] args) {
         TeacherKreditManager teacherKreditManager = new TeacherKreditManager();
         teacherKreditManager.hesapla();
         KrediUI krediUI = new KrediUI();
         krediUI.kredihesapla(new TeacherKreditManager());
    }
}