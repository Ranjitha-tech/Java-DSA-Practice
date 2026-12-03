package If_else_ladder;

public class StudentDivision {
    public static void main(String[] args) {
        int marks=85;
        if(marks>=60){
            System.out.println("First Division");
        }
        else if(marks>=50){
            System.out.println("Second Division");
        }
        else if(marks>=40){
            System.out.println("Third Division");
        }
        else{
            System.out.println("Fail");
        }
    }
    
}
