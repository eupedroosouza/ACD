import java.lang.reflect.Array;
import java.util.Arrays;

public class Merge3Way {

    public static <T extends Comparable<T>> void merge(Class<T> clazz, T[] A, int p, int q1, int q2, int r) {
        // Calcula o número de cada sub-vetor
        int n1 = q1 - p + 1;
        int n2 = q2 - q1;
        int n3 = r - q2;
        // Cria e popula os sub-vetores
        T[] p1 = (T[]) Array.newInstance(clazz, n1);
        T[] p2 = (T[]) Array.newInstance(clazz, n2);
        T[] p3 = (T[]) Array.newInstance(clazz, n3);
        for (int i = 0; i < n1; i++) {
            p1[i] = A[p + i];
        }
        for (int i = 0; i < n2; i++) {
            p2[i] = A[q1 + 1 + i];
        }
        for (int i = 0; i < n3; i++) {
            p3[i] = A[q2 + 1 + i];
        }

        int i = 0, j = 0, k = 0;
        int idx = p;

        // Enquanto existir elementos em todos os sub-vetores
        // Verifica o valor com um dos vetores para encontrar o menor elemento
        // Depois verifica com o outro e realiza a troca
        while (i < n1 && j < n2 && k < n3) {
            if (p1[i].compareTo(p2[j]) <= 0) {
                if (p1[i].compareTo(p3[k]) <= 0) {
                    A[idx] = p1[i];
                    i++;
                } else {
                    A[idx] = p3[k];
                    k++;
                }
            } else {
                if (p2[j].compareTo(p3[k]) <= 0) {
                    A[idx] = p2[j];
                    j++;
                } else {
                    A[idx] = p3[k];
                    k++;
                }
            }
            idx++;
        }

        // Etapa do Merge em 2 vias novamente, uma das vias já esgotou os seus elementos

        // Enquanto existir elementos nos sub-vetores p1 e p2 (p3 já acabou)
        while (i < n1 && j < n2) {
            if (p1[i].compareTo(p2[j]) <= 0) {
                A[idx] = p1[i];
                i++;
            } else {
                A[idx] = p2[j];
                j++;
            }
            idx++;
        }

        // Enquanto existir elementos nos sub-vetores p1 e p3 (p2 já acabou)
        while (i < n1 && k < n3) {
            if (p1[i].compareTo(p3[k]) <= 0) {
                A[idx] = p1[i];
                i++;
            } else {
                A[idx] = p3[k];
                k++;
            }
            idx++;
        }


        // Enquanto existir elementos nos sub-vetores p2 e p3 (p1 já acabou)
        while (j < n2 && k < n3) {
            if (p2[j].compareTo(p3[k]) <= 0) {
                A[idx] = p2[j];
                j++;
            } else {
                A[idx] = p3[k];
                k++;
            }
            idx++;
        }

        // Joga o que sobrar no final do array
        // Apenas uma dessas condições será verdadeiro ou i, ou j, ou k
        while (i < n1) {
            A[idx] = p1[i];
            i++;
            idx++;
        }
        while (j < n2) {
            A[idx] = p2[j];
            j++;
            idx++;
        }
        while (k < n3) {
            A[idx] = p3[k];
            k++;
            idx++;
        }

    }

    public static <T extends Comparable<T>> void sort0(Class<T> clazz, T[] A, int p, int r) {
        // Se há somente um ou zero elementos entre p e r
        if (p >= r) {
            return;
        }

        // Tamanho do intervalo entre p e r
        int range = r - p;
        // Tamanho de cada sub-vetor, dividido por 3 por ser 3 way
        int size = range / 3;
        // Calcula o endereço final do primeiro sub-vetor
        int q1 = p + size;
        // Calcula o endereço final do segundo sub-vetor
        int q2 = p + 2 * size;

        // Chamadas recursivas
        // Chama de p até q
        sort0(clazz, A, p, q1);
        // Chama de q1 + 1 (sem incluir q1) até q2
        sort0(clazz, A, q1 + 1, q2);
        // Chama de q2 + 1 (sem incluir q2) até r
        sort0(clazz, A, q2 + 1, r);

        merge(clazz, A, p, q1, q2, r);
    }

    public static <T extends Comparable<T>> void sort(Class<T> clazz, T[] A) {
        sort0(clazz, A, 0, A.length - 1);
    }

    public static void main(String[] args) {
        Integer[] arr = {10, 4, 2, 5, 22, 12, 7, 9, 3, 11};

        System.out.println("Entrada: " + Arrays.toString(arr));
        sort(Integer.class, arr);
        System.out.println("Ordenada: " + Arrays.toString(arr));
    }


}
