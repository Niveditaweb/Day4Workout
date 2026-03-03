import java.util.Scanner;
public class ArraSearch{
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
        System.out.println("Enter the search element ");
        int se=s.nextInt();
        boolean found = false;   
        for(int i = 0; i < n; i++) {
            if(arr[i] == se) {
                System.out.println("Element found at index " + i);
                found = true;
                break;
            }
        }
        if(!found) {
            System.out.println("Element not found");
        }
    }
}
