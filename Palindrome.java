import java.util.Scanner;
public class Palindrome{
    public static void main(String[] args){
            int n , temp ,rev = 0, digit ;
            Scanner sc = new Scanner(System.in);
            System.out.println("Enter the number value : ");
            n = sc.nextInt();
            temp = n;
            while (n > 0){
                digit = n % 10;
                rev = rev * 10 + digit;
                n = n / 10;
           }
           if (temp == rev ){
                System.out.println(temp + " is a Palindrome.");
           }
           else{
                System.out.println(temp + " is not a Palindrome.");
           }
      }


}