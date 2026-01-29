package com.tcs.assignemntss.oops;

public interface Single {
    void show();
}

class Demo implements Single {
    public void show() {
        System.out.println("NEW UPDATED OUTPUT – INTERFACE WORKING");
    }

    public static void main(String[] args) {
        Single obj = new Demo();
        obj.show();
    }
}
