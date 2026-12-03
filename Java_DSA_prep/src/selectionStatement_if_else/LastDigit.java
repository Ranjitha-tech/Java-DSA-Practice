package selectionStatement_if_else;

public class LastDigit {
	public static void main(String[]args) {
		int num=123456;
		int lastdigit=num%10;
		if(lastdigit%2==0) {
			System.out.println("The last digit is even");
		}
		else {
			System.out.println("The last digit is odd");
		}
		
	}

}
