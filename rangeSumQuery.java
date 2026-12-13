public class rangeSumQuery {
    public static void main(String[] args){
        int[] arr = {2, 4, 6, 8};
int n = arr.length;
// 2, 6,10,18

int[] prefix = new int[n];
prefix[0] = arr[0];

// build prefix sum
for (int i = 1; i < n; i++) {
    prefix[i] = prefix[i - 1] + arr[i];
}
for (int i = 0; i < n; i++) {
    System.out.println(prefix[i]);
}

// query L = 1, R = 3
int L = 1, R = 3;
int sum = prefix[R] - prefix[L - 1];

System.out.println(sum); // output = 18
    }
}
