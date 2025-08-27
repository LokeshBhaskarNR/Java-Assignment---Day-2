package Assignment;
import java.util.*;

public class SortArray {

	public static void main(String[] args) {
		
		Scanner in = new Scanner(System.in);
		
		System.out.println("ENTER VALUE OF N : ");
		int n = in.nextInt();
		
		int[] arr = new int[n];
		
		System.out.println("ENTER ARRAY ELEMS : ");
		for(int index=0; index<n; index++) {
			arr[index] = in.nextInt();
		}
		
		Arrays.sort(arr);
        System.out.println("SORTED ARRAY : "+Arrays.toString(arr));
		
		in.close();

	}

}
