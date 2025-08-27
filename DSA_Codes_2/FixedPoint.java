package Assignment;
import java.util.*;

public class FixedPoint {
	
    public static Object findFixedPoint(int[] arr) {
        int left = 0, right = arr.length - 1;
        while (left <= right) {
            int mid = (left + right) / 2;
            if (arr[mid] == mid)
                return mid;
            else if (arr[mid] < mid)
                left = mid + 1;
            else
                right = mid - 1;
        }
        return false;
    }

    public static void main(String[] args) {
    	
    	Scanner in = new Scanner(System.in);
    	
    	System.out.println("ENTER THE VALUE OF N : ");
    	int n = in.nextInt();
    	
        int[] arr = new int[n];
        
        System.out.println("ENTER ARRAY ELEMENTS : \n");
        for(int index=0; index<n; index++) {
        	arr[index] = in.nextInt();
        }
        
        System.out.println("FIXED POINT = "+findFixedPoint(arr));
        
        in.close();
    }

}
