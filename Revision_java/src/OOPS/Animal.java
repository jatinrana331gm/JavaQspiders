package OOPS;

class Animal {
    void bark() {
        System.out.println("Animal bark");
    }

    public static void main(String[] args) {
        Animal a1 = new Animal();
        a1.bark();

        Animal a2 = new Dog();
        a2.bark();
        
        Dog d = new Dog();
        d.bark();
        
        Monkey m = new Monkey();
        m.bark();
        
        Cow c1 = new Cow();
        c1.bark();
    }
}

class Dog extends Animal {
    @Override
    void bark() {
        System.out.println("Dog barking");
    }
}

class Monkey extends Dog{
	void bark() {
		System.out.println("monkey bark");
	}
}

class Cow extends Animal  {
	void bark() {
		System.out.println("cow barking");
	}
}