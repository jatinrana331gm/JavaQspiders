package com.tcs.assignmentss.second;

class ShoppingCart {

    void addProduct(int productId) {
        System.out.println("Added product with ID: " + productId);
    }

    void addProduct(int productId, int quantity) {
        System.out.println("Added product ID: " + productId + " with quantity: " + quantity);
    }

    void addProduct(int productId, int quantity, String couponCode) {
    System.out.println("Added product ID: " + productId + ", quantity: " + quantity + ", coupon: " + couponCode);
    }


    public static void main(String[] args) {
        ShoppingCart cart = new ShoppingCart();
        cart.addProduct(101);
        cart.addProduct(101, 2);
        cart.addProduct(101, 2, "DIWALI50");
    }
}

