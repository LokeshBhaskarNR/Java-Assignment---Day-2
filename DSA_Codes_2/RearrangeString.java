package Assignment;
import java.util.*;

public class RearrangeString {

    public static String rearrange(String s) {
        Map<Character, Integer> freq = new HashMap<>();
        for (char c : s.toCharArray())
            freq.put(c, freq.getOrDefault(c, 0) + 1);

        PriorityQueue<Map.Entry<Character, Integer>> maxHeap =
                new PriorityQueue<>((a, b) -> b.getValue() - a.getValue());
        maxHeap.addAll(freq.entrySet());

        StringBuilder result = new StringBuilder();
        Map.Entry<Character, Integer> prev = null;

        while (!maxHeap.isEmpty()) {
            Map.Entry<Character, Integer> curr = maxHeap.poll();
            result.append(curr.getKey());
            curr.setValue(curr.getValue() - 1);

            if (prev != null && prev.getValue() > 0)
                maxHeap.add(prev);

            prev = curr;
        }

        return result.length() == s.length() ? result.toString() : null;
    }

    public static void main(String[] args) {
    	
    	String str;
    	
    	Scanner in = new Scanner(System.in);
    	System.out.println("ENTER STRING : ");
    	str = in.nextLine();
    	
        System.out.println("\nREARRANGED STRING : "+rearrange(str)); 

        in.close();
    }


}
