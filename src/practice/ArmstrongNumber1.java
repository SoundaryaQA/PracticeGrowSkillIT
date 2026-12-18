package practice;

import java.util.Scanner;

public class ArmstrongNumber1 {

	public static void main(String[] args) {
Scanner sc= new Scanner(System.in);
		
		System.out.println("Enter the number");
		
	int num=sc.nextInt();
	 int temp=num;
	int sum=0;
	while(num!=0) {
	int	reminder=num%10;
		sum=sum+(reminder*reminder*reminder);
		num=num/10;
	}
		if(sum==temp) {
			System.out.println("This is Armstrong number");
		}
		else {
		System.out.print("This is not Armstrong number");
	}
	
	}

}
