package selectionStatement_if_else_if;

public class ElectricityCharge {
	public static void main(String[]args) {
		int units=120;
		if(units<=100) {
			System.out.println("The electricity charges are:"+units*2);
		}
		else if(units>=101 && units<=200) {
			System.out.println("The electricity charges are:"+units*3);
		}
		else if(units>=201) {
			System.out.println("The electricity charges are:"+units*5);
		}
	}

}
