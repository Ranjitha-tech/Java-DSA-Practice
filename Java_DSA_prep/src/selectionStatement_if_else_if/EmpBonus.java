package selectionStatement_if_else_if;

public class EmpBonus {
	public static void main(String[]args) {
		int exp=7;
		if(exp<2) {
			System.out.println("Bonus is 0%");
		}
		else if(exp>=2 && exp<=5) {
			System.out.println("Bonus is 5%");
		}
		else if(exp>=6 && exp<=10) {
			System.out.println("Bonus is 10%");
		}
		else {
			System.out.println("Bonus is 15%");
		}
	}

}
