package pe.utp.micromouse.student;

/** STUB opcional: ordene resultados experimentales por pasos o eficiencia usando Shell Sort. */
public final class StudentShellSortResults {

    private StudentShellSortResults() {
    }

    public static void sortBySteps(int[] values) {

        int salto = values.length / 2;

        while (salto > 0) {

            for (int i = salto; i < values.length; i++) {

                int aux = values[i];
                int j = i;

                while (j >= salto && values[j - salto] > aux) {
                    values[j] = values[j - salto];
                    j = j - salto;
                }
                values[j] = aux;
            }
            salto = salto / 2;
        }
    }
}
