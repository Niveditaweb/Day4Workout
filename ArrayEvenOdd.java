import java.util.Scanner;
public class ArrayEvenOdd{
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
        int[] even=new int[n];
        int[] odd=new int[n];
        int evencount=0;
        int oddcount=0;
       for(int i=0;i<n;i++){
        if(arr[i]%2==0){
            even[evencount]=arr[i];
            evencount++;
        }
        else{
            odd[oddcount]=arr[i];
            oddcount++;
        }
       }
       System.out.println("the number of even elements:"+evencount+", the even element are ");
       for(int i=0;i<evencount;i++){
        System.out.println(even[i]+" ");
       }
       System.out.println("the number of odd elements:"+oddcount+" ,the odd element are ");
       for(int i=0;i<oddcount;i++){
        System.out.println(odd[i]+" ");
       }
    }
    
}
