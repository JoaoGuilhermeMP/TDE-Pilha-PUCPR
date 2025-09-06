package Ex03;

public class MergeVetor {

    public static int[] merge(int[] A, int tamanhoA, int[] B, int tamanhoB) {
        int[] C = new int[tamanhoA + tamanhoB];

        int i = 0, j = 0, k = 0;

        while (i < tamanhoA && j < tamanhoB) {
            if (A[i] <= B[j]) {
                C[k++] = A[i++];
            } else {
                C[k++] = B[j++];
            }
        }

        while (i < tamanhoA) {
            C[k++] = A[i++];
        }

        while (j < tamanhoB) {
            C[k++] = B[j++];
        }

        return C;
    }
}
