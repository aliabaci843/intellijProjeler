package smartcalcproject.base;

public abstract class CalcBase {

    protected String name;
    protected double result;

    public CalcBase() {
        this.name = name;
        this.result = result;
    }
    public void printResult(){
        System.out.printf("%s sonucu: %.2f%n", name, result);
    }

    public abstract void start();

}
