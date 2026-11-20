package selectionStatement_if_else_if;

public class LargestAmong3 {
	public static void main(String[]args) {
		int a=16;
		int b=89;
		int c=45;
		
		if(a>b && a>c) {
			System.out.println(a+" Is the gretest among 3 numbers");
		}
		else if(b>a && b>c) {
			System.out.println(b+" Is the greatest among 3 numbers");
		}
		else {
			System.out.println(c+" Is the greatest among 3 numbers");
		}
	}
 
}
