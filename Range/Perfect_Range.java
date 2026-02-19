import java.util.Scanner;

class Perfect_Range{
    public static void main(String [] args){

        for(int i=1; i<=100; i++){
            int n=i;
            int sum=0;

            for(int j=1; j<n; j++){
                if(n%j==0){
                    sum=sum+j;
                }
            }

            if(n==sum){
                System.out.println(n + " is a Perfect Number");
            }
            else{
                System.out.println(n + " is not a Perfect Number");
            }
        }
    }
}