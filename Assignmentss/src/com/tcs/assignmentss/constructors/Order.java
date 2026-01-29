package com.tcs.assignmentss.constructors;

public class Order {

    int orderId;
    String orderItem;
    int orderQuantity;
    double orderPrice;
    String orderStatus;  

    Order(int orderId, String orderItem, int orderQuantity, double orderPrice, String orderStatus) {
        this.orderId = orderId;
        this.orderItem = orderItem;
        this.orderQuantity = orderQuantity;
        this.orderPrice = orderPrice;
        this.orderStatus = orderStatus;
    }

    public static void main(String[] args) {

        Order o1 = new Order(101, "Shoes", 2, 1999.99, "Delivered");
        Order o2 = new Order(102, "Mobile Phone", 1, 15999.50, "Shipped");
        Order o3 = new Order(103, "Laptop", 1, 55999.00, "Processing");
        Order o4 = new Order(104, "Watch", 3, 4999.00, "Cancelled");
        Order o5 = new Order(105, "Headphones", 2, 2999.00, "Delivered");

        System.out.println(o1.orderId);
        System.out.println(o1.orderItem);
        System.out.println(o1.orderQuantity);
        System.out.println(o1.orderPrice);
        System.out.println(o1.orderStatus);
        System.out.println("----------------------");

        System.out.println(o2.orderId);
        System.out.println(o2.orderItem);
        System.out.println(o2.orderQuantity);
        System.out.println(o2.orderPrice);
        System.out.println(o2.orderStatus);
        System.out.println("----------------------");

        System.out.println(o3.orderId);
        System.out.println(o3.orderItem);
        System.out.println(o3.orderQuantity);
        System.out.println(o3.orderPrice);
        System.out.println(o3.orderStatus);
        System.out.println("----------------------");

        System.out.println(o4.orderId);
        System.out.println(o4.orderItem);
        System.out.println(o4.orderQuantity);
        System.out.println(o4.orderPrice);
        System.out.println(o4.orderStatus);
        System.out.println("----------------------");

        System.out.println(o5.orderId);
        System.out.println(o5.orderItem);
        System.out.println(o5.orderQuantity);
        System.out.println(o5.orderPrice);
        System.out.println(o5.orderStatus);
        System.out.println("----------------------");
    }
}
