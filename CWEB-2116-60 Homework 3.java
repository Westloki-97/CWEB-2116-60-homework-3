package abstractTest1Pack;

public abstract class ABC {
    ABC() {
        System.out.println("Initializing ABC Class");
    }
    
    void FOO() {
        System.out.println("FOO");
    }
    
    abstract String DAY();
}



package abstractTest1Pack;

public class XYZ extends ABC {
    String DAY() {
        return " THURSDAY";
    }
    
    String DAY(String greeting) {
        return greeting + " THURSDAY";
    }
}



package abstractTest1Pack;
import java.util.Scanner;

public class TestMain {
    public static void main(String[] args) {
        System.out.print("Enter greeting: ");
        String greetInput = new Scanner(System.in).next();
        XYZ xyz = new XYZ();
        xyz.FOO();
        System.out.println(xyz.DAY(greetInput));
    }
}