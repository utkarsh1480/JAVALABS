
import java.util.HashMap;
import java.util.Map;

public class FibUsingMemorization {
    public static int  nthFib(int n, Map<Integer, Integer> map){
        // check already calculated or not
        if(map.containsKey(n)) return map.get(n);

        // Base cases
        if(n ==0|| n==1) return n;

        // compute if val not exist in map
        int val = nthFib(n-1, map)+ nthFib(n-2, map);

        // store result
       map.put(n, val);

       //return answer
       return val;
    }

    public static void main(String[] args) {
        int n = 10;
     Map<Integer, Integer> map = new HashMap<>();
        System.out.println(nthFib(n, map));
    }
}
