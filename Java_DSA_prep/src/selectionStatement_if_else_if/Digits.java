package selectionStatement_if_else_if;

public class Digits {
	public static void main(String[]args) {
		int t=345;
		if(t>0 && t<10) {
			System.out.println("The given number is single digit");
		}
		else if(t>10 && t<100) {
			System.out.println("The given number is double digit");
			
		}
		else if(t>100 && t<1000) {
			System.out.println("The given number is three digits");
		}
		else {
			System.out.println("The given number is more than 3 digits");
		}
	}

}
