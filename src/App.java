public class App {
    public static void mostrarTabla(int[][] array) {
        System.out.print("  ");
        for (int i = 0; i < 10; i++) {
            System.out.printf("%5d", i);
        }
        System.out.println();
        System.out.println("  -----------------------------------------------------");
        for (int i = 0; i < 6; i++) {
            System.out.print(i + " |");
            for (int j = 0; j < 10; j++) {
                System.out.printf("%5d", array[i][j]);
            }
            System.out.println(" |");
        }
        System.out.println("  -----------------------------------------------------");
    }

    public static void buscarNumero(int[][] array, int numero) {
        for (int i = 0; i < 6; i++) {
            for (int j = 0; j < 10; j++) {
                if (numero == array[i][j]) {
                    System.out.println("fila " + i + ", columna " + j + ".");
                }
            }
        }

    }

    public static int buscarMaximo(int[][] array) {
        int maximo = 0;
        for (int i = 0; i < 6; i++) {
            for (int j = 0; j < 10; j++) {
                if (array[i][j] > maximo) {
                    maximo = array[i][j];
                }
            }
        }
        return maximo;
    }

    public static int buscarMinimo(int[][] array) {
        int minimo = Integer.MAX_VALUE;
        for (int i = 0; i < 6; i++) {
            for (int j = 0; j < 10; j++) {
                if (array[i][j] < minimo) {
                    minimo = array[i][j];
                }
            }
        }
        return minimo;
    }

    public static boolean seRepite(int[][] array, int numeroAInsertar) {
        for (int i = 0; i < 6; i++) {
            for (int j = 0; j < 10; j++) {
                if (array[i][j] == numeroAInsertar)
                    return true;
            }
        }
        return false;
    }

    public static void main(String[] args) throws Exception {
        int[][] array;
        int numeroAInsertar = 0;
        array = new int[6][10];
        for (int i = 0; i < 6; i++) {
            for (int j = 0; j < 10; j++) {
                do {
                numeroAInsertar = (int)(Math.random() * 1001);
                } while (seRepite(array, numeroAInsertar));
                array[i][j] = numeroAInsertar;
            }
        }
        mostrarTabla(array);
        System.out.print("El máximo es " + buscarMaximo(array) + " y está en la ");
        buscarNumero(array, buscarMaximo(array));
        System.out.print("El mínimo es " + buscarMinimo(array) + " y está en la ");
        buscarNumero(array, buscarMinimo(array));
    }
}
