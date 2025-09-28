package ChapterFourExamplesExercises;

public class TabularOutput {
    public static void main(String[] args) {

        System.out.println(" N          N2          N3          N4: ");
        int N = 1;
        while (N <= 5) {
            int N2 = N * N;
            int N3 = N * N * N;
            int N4 = N * N * N * N;
            System.out.printf( " %d          %d           %d           %d%n",N, N2, N3, N4);
            N++;
        }
    }
}

