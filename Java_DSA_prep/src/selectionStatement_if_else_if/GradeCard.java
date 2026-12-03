package selectionStatement_if_else_if;

public class GradeCard {
	public static void main(String[]args) {
		int marks=67;
		if(marks>75) {
			System.out.println("The student scored Distinction");
		}
		else if(marks<75 && marks>=60) {
			System.out.println("The student score First class");
		}
		else if(marks<60 && marks>=35) {
			System.out.println("The student scored second class");
		}
		else if(marks<35) {
			System.out.println("The student is Failed in Exam");
		}
	}

}
