package smartlibraryproject.util;

public class IDGenerator {

    private static int memberCounter = 1000;

    public static int nextMemeberId(){
        return memberCounter;
    }
}
