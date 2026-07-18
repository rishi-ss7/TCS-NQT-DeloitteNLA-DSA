import java.util.*;
public class factorialLogic{
    public static void main(String arges[]){
        Scanner sc=new Scanner(System.in);
        long n =sc.nextLong();
        long fact=1;
        for(long i =1;i<=n-2;i++){
            fact*=i;

        }
        long res=2*fact;
        System.out.println(res);
        

    }
}