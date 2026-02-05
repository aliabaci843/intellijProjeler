package InterfaceDemo;

public class Worker  implements IWorkable, IPayable {

    @Override
    public void work() {

    }

    @Override
    public void pay() {
        System.out.println("salary paid.");
    }
}
