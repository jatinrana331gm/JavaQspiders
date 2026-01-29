package concepts3;

// Abstract base class
public abstract class Users {
    abstract void quality();
    abstract void speed();
}

// Abstract class implementing one method
abstract class L extends Users {
    public void quality() {
        System.out.println("regr");
    }
}

// Concrete class that completes the remaining method
class Test extends L {

    public void speed() {
        System.out.println("fast speed");
    }

    public static void main(String[] args) {
        Test t = new Test();
        t.quality();
        t.speed();
    }
}
