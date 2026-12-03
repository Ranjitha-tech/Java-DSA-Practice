package If_else_ladder;
public class SalaryTax {
    public static void main(String[] args) {
        int salary=50000;
        if(salary<=250000){
            System.out.println("No tax");
        }
        else if(salary>250000 && salary<=500000){
            System.out.println("Tax is 5%");
        }
        else if(salary>500000 && salary<=1000000){
            System.out.println("Tax is 20%");
        }
        else{
            System.out.println("Tax is 30%");
        }
    }
    
}