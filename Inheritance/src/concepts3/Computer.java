package concepts3;

// Abstract base class
public abstract class Computer {
    abstract void quality();
    abstract void speed();
}

// Concrete class
class P extends Computer {

    public void quality() { System.out.println("good quality"); }
    public void speed() { System.out.println("fast speed"); }
    public void m2(int a, int b) { System.out.println(a + b); }

    // Inner class Laptop
    class Laptop extends Computer {
        public void quality() { System.out.println("Laptop quality"); }
        public void speed() { System.out.println("Laptop speed"); }

        // Abstract inner class Vivio
        abstract class Vivio extends Computer {
            public void rule() { System.out.println("Tiger jinda hai"); }
        }

        // Concrete subclass of Vivio
        class VivoImpl extends Vivio {
            public void quality() { System.out.println("Vivo quality"); }
            public void speed() { System.out.println("Vivo speed"); }
        }
        
        class Android extends Vivio {
            public void quality() { System.out.println("Android: good quality"); }
            public void speed() { System.out.println("Android: fast speed"); }
            public void system() { System.out.println("Android system method"); }
        }
        
        abstract class Tv extends Vivio{
        	public void remote() {
        		System.out.println("tv have a remote");
        	}
        	public void channels() {
        		System.out.println("have chaannerls");
        	}
        }
    }

    public static void main(String[] args) {
        P p = new P();

        // Call methods of P
        Computer e = p;
        e.quality();
        e.speed();
        p.m2(24, 450);

        // Laptop instance
        P.Laptop lap = p.new Laptop();
        lap.quality();
        lap.speed();

        // Vivio instance
        P.Laptop.VivoImpl v = lap.new VivoImpl();
        v.quality();
        v.speed();
        v.rule();
        
        P.Laptop.Android android = lap.new Android();
        android.quality();   // Android: good quality
        android.speed();     // Android: fast speed
        android.rule();      // Tiger jinda hai
        android.system();    // Android system method
        
        P.Laptop.Tv t =lap.new Tv();
        t.channels();
        t.remote();
    }
}
