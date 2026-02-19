import java.util.Scanner;

class Perfect_Single{
    public static void main(String [] args){
        Scanner scan=new Scanner(System.in);

        System.out.println("Enter the Number: ");
        int n=scan.nextInt();
        int sum=0;

        for(int i=1; i<n; i++){
            if(n%i==0){
                sum=sum+i;
            }
        }

        if(n==sum){
            System.out.println(n + " is Perfect Number");
        }
        else{
            System.out.println(n + " is not a Perfect Number");
        }
    }
}