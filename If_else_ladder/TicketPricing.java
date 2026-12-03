package If_else_ladder;

public class TicketPricing {
    public static void main(String[] args) {
        int age=25;
        if(age<5){
            System.out.println("Free ticket");
        }
        else if(age>=5 && age<=12){
            System.out.println("Child ticket");
        }
        else if(age>12 && age<=60){
            System.out.println("Adult ticket");
        }
        else{
            System.out.println("Senior citizen ticket");
        }
    }
    
}
