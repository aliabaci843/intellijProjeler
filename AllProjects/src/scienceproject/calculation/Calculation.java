package scienceproject.calculation;

public abstract class Calculation {
    protected String CalculationName;

    public Calculation(String CalculationName) {
        this.CalculationName = CalculationName;
    }
    public void printInfo(){
        System.out.println(" İşleminizin adı: "+ CalculationName );
    }
    public abstract double Calculate();

}
