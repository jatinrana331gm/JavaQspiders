import java.util.Scanner;

class Ecommercee{

public static void main(String[]args){

Scanner s = new Scanner(System.in);
System.out.println("Enter the age ");
int age = s.nextInt();

System.out.println("Enter the purchased price  ");
int purchasedPrice = s.nextInt();
double total_price_after_discount = purchasedPrice;



if(age >= 13 && age<=10){
total_price_after_discount  = purchasedPrice - purchasedPrice*0.05;
if(total_price_after_discount > 5000){

total_price_after_discount = total_price_after_discount - total_price_after_discount*0.05;
}} else if ( age >=20 && age <=29) {

total_price_after_discount = purchasedPrice - purchasedPrice * 0.06;
if(
total_price_after_discount <4000){

total_price_after_discount = 
total_price_after_discount - 


System.out.println("purchase price " + purchasedPrice);
System.out.println("total_price_after_discount" + total_price_after_discount);
System.out.println("Discount " + (purchasedPrice  - 
total_price_after_discount));

}}
