package Assignment;
import java.util.*;

public class TwoSum {
	
    public static boolean hasPairWithSum(int[] nums, int k) {
    	
        HashSet<Integer> seen = new HashSet<>();
        
        for (int num : nums) {
            if (seen.contains(k - num)) {
                return true;
            }
            seen.add(num);
        }
        return false;
    }

	public static void main(String[] args) {
		
		Scanner in = new Scanner(System.in);
		
		System.out.println("ENTER NUMBER OF ELEMENTS IN ARR : ");
		int n = in.nextInt();
		
		int[] arr = new int[n];
		
		System.out.println("ENTER ARRAY ELEMS : \n");
		for(int index=0; index<n; index++) {
			arr[index] = in.nextInt();
		}
		
		System.out.println("ENTER VALUE OF K : ");
		int k = in.nextInt();

        System.out.println(hasPairWithSum(arr, k));

        in.close();
	}

}
