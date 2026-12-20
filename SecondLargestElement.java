
import java.util.Scanner;
public class SecondLargestElement{
    public static void main(String[] args) {
        Scanner ip=new Scanner(System.in);
        int n=ip.nextInt();
        int[] arr=new int[n];
        for (int i = 0; i < n; i++) {
    arr[i] = ip.nextInt();
}
        int lg=Integer.MIN_VALUE;
        int slg=Integer.MIN_VALUE;
        for(int i=0;i<n;i++){
            if(arr[i]>lg){
                slg=lg;
                lg=arr[i];

            }
            else if(arr[i]>slg && arr[i]<lg){
                slg=arr[i];
            }
        }
        if(slg==Integer.MIN_VALUE){
            System.out.println("-1");
        }
        System.out.println(slg);
        ip.close();
    }
}