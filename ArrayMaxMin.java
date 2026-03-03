import java.util.Scanner;
public class ArrayMaxMin{
    public static void main(String[] args) {
        Scanner s=new Scanner(System.in);
        System.out.println("Enter the number of elements");
        int n=s.nextInt();
        int[] arr=new int[n];
        System.out.println("Enter the array elements");
        for(int i=0;i<n;i++){
            arr[i]=s.nextInt();
        }
        System.out.println("The Array Elements are ");
        for(int i=0;i<n;i++){
            System.out.println(arr[i]);
        }
        int max=arr[0];
       for(int i=0;i<n;i++){
        if(max<=arr[i]){
            max=arr[i];
        }
       }
       System.out.println("the max value is  "+max);
       int min=arr[0];
       for(int i=0;i<n;i++){
        if(min>=arr[i]){
            min=arr[i];
        }
       }
       System.out.println("the min value is  "+min);
    }
    
}
