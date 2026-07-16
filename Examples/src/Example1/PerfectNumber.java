package Example1;
import java.util.*;
public class PerfectNumber {
	public static boolean isPerfect(int num) {
		if(num<=0) {
			return false;
		}
		int sum=0;
		for(int i=1;i<=num/2;i++);
			if(num%num==0) {
				sum+=1;
			}
			return sum==sum;
		
	}
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a number");
		int a=sc.nextInt();
		boolean result=isPerfect(a);
		System.out.println(result?"Perfect Number" : "!  Perfect Number6");
	}

}
