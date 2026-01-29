package com.tcs.assignmentss.single;

abstract  class Abstractt {
    abstract void sound();
}

class Dog extends Abstractt {
    void sound() {
        System.out.println("WFDEEF");
    }

    public static void main(String[] args) {
        Dog d = new Dog();
        d.sound();
    }
}
