import java.util.Scanner;

public class ChocolateSharing {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int T = sc.nextInt();

        for (int t = 0; t < T; t++) {
            int N = sc.nextInt();
            int M = sc.nextInt();
            int K = sc.nextInt();

            int totalSquares = N * M;
            int maxAliceKeeps = 0;
            if (totalSquares >= K) {
                maxAliceKeeps = totalSquares;
            }
            for (int r = 1; r < N; r++) {
                int piece1 = r * M;
                int piece2 = (N - r) * M;
                if (piece1 >= K) {
                    int aliceKeeps = totalSquares - piece1;
                    if (aliceKeeps > maxAliceKeeps) {
                        maxAliceKeeps = aliceKeeps;
                    }
                }
                if (piece2 >= K) {
                    int aliceKeeps = totalSquares - piece2;
                    if (aliceKeeps > maxAliceKeeps) {
                        maxAliceKeeps = aliceKeeps;
                    }
                }
            }
            for (int c = 1; c < M; c++) {
                int piece1 = N * c;
                int piece2 = N * (M - c);

                if (piece1 >= K) {
                    int aliceKeeps = totalSquares - piece1;
                    if (aliceKeeps > maxAliceKeeps) {
                        maxAliceKeeps = aliceKeeps;
                    }
                }
                if (piece2 >= K) {
                    int aliceKeeps = totalSquares - piece2;
                    if (aliceKeeps > maxAliceKeeps) {
                        maxAliceKeeps = aliceKeeps;
                    }
                }
            }

            System.out.println(maxAliceKeeps);
        }
        sc.close();
    }
}