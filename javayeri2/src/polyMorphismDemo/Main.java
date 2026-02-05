package polyMorphismDemo;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

    /*   polyMorphismDemo.BaseLogger[] loggers = new polyMorphismDemo.BaseLogger[] {new polyMorphismDemo.FileLogger(), new polyMorphismDemo.EmailLogger(), new polyMorphismDemo.DataBaseLogger(), new polyMorphismDemo.ConsoleLogger()};

       for (polyMorphismDemo.BaseLogger logger : loggers) {
           logger.log("log message");
       }*/

        CustomerManager customerManager = new CustomerManager(new DataBaseLogger());
        customerManager.Add();
    }
}