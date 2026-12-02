import java.util.Scanner;

public class atmSystem{
    public static void main(String[]args){
        Scanner input = new Scanner(System.in);

        int correctPin = 1234;
        int x = 3;

        while(x  > 0){
            System.out.print("Enter your ATM pin: ");
            int pin = input.nextInt();

            if(pin == correctPin){
                System.out.print("Access Granted. Welcome!");
                break;

            }else{
                x = x-1;
            }
            
            if( x > 0){
                System.out.println("Incorrect pin, you have "+x+" tries remaining");
            }else {
                System.out.print("Card Blocked due to too many attempts");
            }


        }
    }
}
