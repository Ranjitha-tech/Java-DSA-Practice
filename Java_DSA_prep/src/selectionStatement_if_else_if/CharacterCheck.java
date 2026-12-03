package selectionStatement_if_else_if;

public class CharacterCheck {
	public static void main(String[]args) {
		char ch='u';
		if(ch>='A' && ch<='Z') {
			System.out.println(ch+" is in upper case");
		}
		else if(ch>='a' && ch<='z') {
			System.out.println(ch+" is in lowerCase");
		}
		else if(ch>='0' && ch<='9') {
			System.out.println(ch+" is an digit");
		}
		else {
			System.out.println(ch+" Is an special character");
		}
	}
	

}
