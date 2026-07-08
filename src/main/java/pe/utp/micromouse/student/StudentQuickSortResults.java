package pe.utp.micromouse.student;

/** STUB opcional: ordene resultados experimentales por pasos o eficiencia usando Quick Sort. */
public final class StudentQuickSortResults {

    private StudentQuickSortResults() {
    }

    public static void sortBySteps(int[] values) {

        quickSort(values, 0, values.length - 1);
    }

    private static void quickSort(int[] values, int inicio, int fin) {

        if (inicio < fin) {

            int pivote = dividir(values, inicio, fin);

            quickSort(values, inicio, pivote - 1);
            quickSort(values, pivote + 1, fin);
        }
    }

    private static int dividir(int[] values, int inicio, int fin) {

        int pivote = values[fin];
        int i = inicio - 1;

        for (int j = inicio; j < fin; j++) {

            if (values[j] <= pivote) {

                i++;

                int aux = values[i];
                values[i] = values[j];
                values[j] = aux;
            }
        }

        int aux = values[i + 1];
        values[i + 1] = values[fin];
        values[fin] = aux;

        return i + 1;
    }
}
