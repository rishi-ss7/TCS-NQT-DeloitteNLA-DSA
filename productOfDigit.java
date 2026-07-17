import java.util.*;
public class productOfDigit{
    public static void main(String arges[]){
        Scanner sc =new Scanner(System.in);
       long n=sc.nextLong();
       long res=1;
       while(n>0){
        res*=n%10;
        n/=10;
       }
       System.out.print(res);

    }
}