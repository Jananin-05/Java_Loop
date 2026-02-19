import java.util.Scanner;

class Palindrome_Range{
    public static void main(String [] args){
       for(int j=151; j<=156; j++){

            int n=j;
            int rev=0;

            while(n>0){
                int rem=n%10;
                rev=rev*10+rem;
                n=n/10;
            }

        if(rev==j){
            System.out.println(j + " is a Palindrome Number");
        }
        else{
            System.out.println(j + " is not a Palindrome Number");
        }

       }
    }
}