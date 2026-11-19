package selectionStatement_if_else;

public class CharacterCheck {
	public static void main(String[]args) {
		char c='Q';
		if(c>'A' && c<'Z') {
			System.out.println("The entered character is in uppercase");
		}
		else {
			System.out.println("The entered character is in lowercase");
		}
	}

}
