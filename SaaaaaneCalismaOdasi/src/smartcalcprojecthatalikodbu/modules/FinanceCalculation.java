package smartcalcprojecthatalikodbu.modules;






public class FinanceCalculation extends CalculationBase implements Calculable {
    private Scanner scanner = new Scanner(System.in);

    public FinanceCalculation(String name, double result) {
        super(name, result);
    }




    @Override
    public void start() {
        try {
            System.out.println("\nFinansal Hesaplamalar");
            System.out.println("1- Basit Faiz\n2- Bileşik Faiz\n3- Net Maaş\n4- Kur Dönüşümü\n5- Yıllık Tasarruf");
            System.out.print("Seçiminiz: ");
            int choice = scanner.nextInt();

            switch (choice) {
                case 1:
                    simpleInterest(); break;
                case 2:
                    compoundInterest(); break;
                case 3:
                    netSalary(); break;
                case 4:
                    currencyExchange(); break;
                case 5:
                    annualSavings(); break;
                default:
                    throw new InvalidChoiceException("Geçersiz seçim!");
            }
        } catch (InvalidChoiceException | InvalidValueException e) {
            System.out.println("Hata: " + e.getMessage());
        }
    }

    private void simpleInterest() throws InvalidValueException {
        System.out.print("Anapara (P) giriniz: ");
        double P = scanner.nextDouble();
        System.out.print("Faiz oranı (R) giriniz: ");
        double R = scanner.nextDouble();
        System.out.print("Zaman (T yıl) giriniz: ");
        double T = scanner.nextDouble();

        if(P<=0 || R<=0 || T<=0) throw new InvalidValueException("Değerler pozitif olmalı!");
        result = P * R * T / 100;
        name = "Basit Faiz";
        printResult();
    }

    private void compoundInterest() throws InvalidValueException {
        System.out.print("Anapara (P) giriniz: ");
        double P = scanner.nextDouble();
        System.out.print("Faiz oranı (R) giriniz: ");
        double R = scanner.nextDouble();
        System.out.print("Zaman (T yıl) giriniz: ");
        double T = scanner.nextDouble();

        if(P<=0 || R<=0 || T<=0) throw new InvalidValueException("Değerler pozitif olmalı!");
        result = P * Math.pow((1 + R/100), T);
        name = "Bileşik Faiz";
        printResult();
    }

    private void netSalary() throws InvalidValueException {
        System.out.print("Maaşınızı giriniz: ");
        double maas = scanner.nextDouble();
        System.out.print("Vergi oranı (%) giriniz: ");
        double vergi = scanner.nextDouble();
        System.out.print("Sigorta kesintisi (%) giriniz: ");
        double sigorta = scanner.nextDouble();

        if(maas<=0 || vergi<0 || sigorta<0) throw new InvalidValueException("Değerler pozitif olmalı!");
        result = maas - (maas*vergi/100) - (maas*sigorta/100);
        name = "Net Maaş";
        printResult();
    }

    private void currencyExchange() throws InvalidValueException, InvalidChoiceException {
        System.out.print("Döviz kuru (1 USD kaç TL): ");
        double rate = scanner.nextDouble();
        System.out.print("Miktar: ");
        double amount = scanner.nextDouble();
        System.out.print("1- TL → USD  2- USD → TL\nSeçiminiz: ");
        int sel = scanner.nextInt();

        if(rate<=0 || amount<=0) throw new InvalidValueException("Değerler pozitif olmalı!");
        if(sel==1) result = amount / rate;
        else if(sel==2) result = amount * rate;
        else throw new InvalidChoiceException("Geçersiz seçim!");

        name = "Kur Dönüşümü";
        printResult();
    }

    private void annualSavings() throws InvalidValueException {
        System.out.print("Aylık gelir: ");
        double gelir = scanner.nextDouble();
        System.out.print("Aylık gider: ");
        double gider = scanner.nextDouble();
        if(gelir<0 || gider<0) throw new InvalidValueException("Değerler pozitif olmalı!");
        result = (gelir - gider) * 12;
        name = "Yıllık Tasarruf";
        printResult();
    }
}
