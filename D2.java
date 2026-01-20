import java.util.*;
class D2{
    public static void main(String s[]){
        int count = 1;
        Scanner sc = new Scanner (System.in);
        Random r = new Random();
        int target = r.nextInt(50);

        System.out.println("In total, You have only five attempts!!");

        while(true){
            System.out.println("Enter a number ");
            int guess = sc.nextInt();
            if(count == 5){
                System.out.println("No attempts left");
                break;
            }
            if(guess == target){
                System.out.println("Congrats!! You guessed right. The number is "+ target);

                break;
            }
            else if(guess>target){
                System.out.println("The target is less than your number....Guess again");
            }
            else{
                System.out.println("The target is greater than your number ...Guess again");
            }
            count++;
            
            }
    }
} 