package com.tcs.assignmentss.constructors;

public class Mobile {

    String mobileBrand;
    String mobileModel;
    double mobilePrice;
    int mobileStorage;
    String mobileColor;
    
    Mobile(String mobileBrand,String mobileModel,double mobilePrice,int mobileStorage, String mobileColor) {
        this.mobileBrand = mobileBrand;
        this.mobileModel = mobileModel;
        this.mobilePrice = mobilePrice;
        this.mobileStorage = mobileStorage;
        this.mobileColor = mobileColor;
    }

    public static void main(String[] args) {
        Mobile s1 = new Mobile("Samsung", "Galaxy S24", 79999.99, 256, "Black");
        Mobile s2 = new Mobile("Apple", "iPhone 15", 89999.50, 128, "Blue");
        Mobile s3 = new Mobile("Redmi", "Note 13 Pro", 23999.00, 256, "White");
        Mobile s4 = new Mobile("Realme", "Narzo 70", 17999.00, 128, "Green");
        Mobile s5 = new Mobile("Vivo", "V30", 32999.00, 256, "Purple");

        System.out.println(s1.mobileBrand);
        System.out.println(s1.mobileModel);
        System.out.println(s1.mobilePrice);
        System.out.println(s1.mobileStorage);
        System.out.println(s1.mobileColor);
        System.out.println("----------------------");

        System.out.println(s2.mobileBrand);
        System.out.println(s2.mobileModel);
        System.out.println(s2.mobilePrice);
        System.out.println(s2.mobileStorage);
        System.out.println(s2.mobileColor);
        System.out.println("----------------------");

        System.out.println(s3.mobileBrand);
        System.out.println(s3.mobileModel);
        System.out.println(s3.mobilePrice);
        System.out.println(s3.mobileStorage);
        System.out.println(s3.mobileColor);
        System.out.println("----------------------");

        System.out.println(s4.mobileBrand);
        System.out.println(s4.mobileModel);
        System.out.println(s4.mobilePrice);
        System.out.println(s4.mobileStorage);
        System.out.println(s4.mobileColor);
        System.out.println("----------------------");

        System.out.println(s5.mobileBrand);
        System.out.println(s5.mobileModel);
        System.out.println(s5.mobilePrice);
        System.out.println(s5.mobileStorage);
        System.out.println(s5.mobileColor);
        System.out.println("----------------------");
    }
}
