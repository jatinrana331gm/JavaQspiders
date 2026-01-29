package FabSeries;

public class Fa {
public static void main(String[] args) {
	
	int n1=0;
	int n2=1;
	
	int start =100;
	int end =200;
	
	while( n1 <=end) {
		if(n1>start && n1<=end) {
			System.out.println(n1);    
			}
			int n3 = n2+n1;
			n1=n2;
			n2=n3;
		}	
	}
}


