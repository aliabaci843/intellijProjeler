package smartcalcprojecthatalikodbu.base;



public abstract class CalculationBase {
    public String name;
    public double result;

    public CalculationBase(String name, double result) {
        this.name = name;
        this.result = result;

    }


    public abstract  void  start();

    public void printResult() {
        System.out.println(name + " : " + result);
    }
}
