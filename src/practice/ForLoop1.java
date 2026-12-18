package practice;

public class ForLoop1 {

	public static void main(String[] args) {
	
		//1.Print numbers from 1 to 20
		
		for (int i=1; i<=20; i++) {
			System.out.println("Forward:" +i);
			
		}
// 2. Print numbers from 20 to 1
		for (int i=20; i>=1; i--) {
			System.out.println("Reverse:" +i);
		}

		// 3. Print even numbers from 1 to 50.
		
		for (int i=2; i<=50; i=i+2) {
			System.out.println("Even num:" +i);
		}
		
	// 4. Print odd numbers from 1 to 50.
		
		for (int i=1; i<=50; i=i+2) {
			System.out.println("Odd num:" +i);
		}
	//5. Print the squares of numbers from 1 to 10.	
		
		for (int i=1; i<=50; i++) {
				
			System.out.println("Square is: " + i*i);
		}
		//6. Print the cubes of numbers from 1 to 10.
		
		for (int i=1; i<=50; i++) {
			
			System.out.println("Cube is: " + i*i*i);
		}
	}

}
