package Example1;
import java.util.*;

public class HarshadNum {
	public static  boolean isHarshad(int num) {
		int original = num;
		int sum = 0;
		while(num>0) {
			int t=num%10;
			sum=sum+t;
			num/=10;
		}
		return original%sum==0;
	}
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a number");
		int a=sc.nextInt();
		boolean result=isHarshad(a);
		System.out.println(result?"Harshad number" : "! Harshad number");
	}

}
