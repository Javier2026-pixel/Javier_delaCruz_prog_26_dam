import java.util.Arrays;
import java.util.Scanner;
import java.util.Random;

public class Actividad5 {
    public static void main(String[] args) {
        // Ejercicio1();
        // Ejercicio2();
        // Ejercicio3();
        // Ejercicio4();
        // Ejercicio5();
        // Ejercicio6();
        // Ejercicio7();
        // Ejercicio8();
        // Ejercicio9();
        // Ejercicio10();
        // Ejercicio11();
        // Ejercicio12();
        // Ejercicio13();
        // Ejercicio14();
        //Ejercicio15();
        Ejercicio16();
    }

    /*
     * 1) Realiza un programa que pida al usuario un número natural n,
     * a partir de ese número le pediremos n veces que nos
     * introduzca otros números que almacenaremos en un array a y
     * mostraremos por pantalla.
     */

    public static void Ejercicio1() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Dime un número ");
        int n = sc.nextInt();

        int[] a = new int[n];
        for (int i = 0; i < n; i++) {
            System.out.println("Dime el número ");
            a[i] = sc.nextInt();
        }
        System.out.println("Los números introducidos son: ");
        for (int i = 0; i < n; i++) {
            System.out.println(a[i]);
        }

    }

    /*
     * 2) Realiza un programa que teniendo un array relleno con
     * valores a de tamaño 5 (no es necesario que los valores los
     * introduzca el usuario) realice una copia del mismo en otra
     * variable array b y lo muestre por pantalla.
     */

    public static void Ejercicio2() {
        int[] a = new int[5];
        a[0] = 1;
        a[1] = 3;
        a[2] = 5;
        a[3] = 6;
        a[4] = 7;

        int[] b;
        b = a;

        System.out.println("Los números introducidos son: ");
        for (int i = 0; i < a.length; i++) {
            System.out.println(b[i]);
        }

        System.out.println(Arrays.toString(b));
    }

    /*
     * 3) Realiza un programa que pida números enteros positivos al
     * usuario y los vaya almacenando en un array a, cuando el
     * usuario introduzca -1 se dejará de pedir números y se
     * mostrará el array a de los números que ha introducido
     * (exceptuando el -1).
     */

    public static void Ejercicio3() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Dime números enteros positivos, cuando quieras parar introduce -1");

        int[] a = new int[100];

        for (int i = 0; i < a.length; i++) {
            a[i] = sc.nextInt();
            int num = a[i];
            if (num == -1) {
                System.out.println("Parar");
                i = 100;
            }

        }
        System.out.println(Arrays.toString(a));

    }

    /*
     * 4) Realiza un programa que pida al usuario un array a de 10
     * elementos y muestre por pantalla un array b que contenga los
     * elementos al revés, finalmente muestra por pantalla el array b.
     */

    public static void Ejercicio4() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Dime 10 números positivos");
        int[] a = new int[10];

        for (int i = 0; i < a.length; i++) {
            int num = sc.nextInt();
            a[i] = num;
        }
        int[] b = new int[10]; // Se puede poner a.length
        int n = 0;
        for (int i = (b.length - 1); i >= 0; i--) { // b[i] = a[a.length -1 -i]
            b[i] = a[n];
            n++;
        }
        for (int i = 0; i < a.length; i++) {
            b[i] = a[a.length - 1 - i];
        }
        System.out.println(Arrays.toString(b));
    }

    /*
     * 5) Realiza un programa que pida al usuario un conjunto de
     * números para un array a de 8 elementos y muestre por
     * pantalla un array b que solo contenga los elementos impares.
     */

    public static void Ejercicio5() {
        System.out.println("Dime 8 números positivos, y te muestro los impares");
        Scanner sc = new Scanner(System.in);
        int[] a = new int[8];
        for (int i = 0; i < a.length; i++) {
            int num = sc.nextInt();
            a[i] = num;
        }
        int[] b = new int[8];
        int pos = 0;
        for (int i = 0; i < a.length; i++) {
            if (a[i] % 2 != 0) {
                b[pos] = a[i];
                pos++;
            }
        }
        // for(int i = 0; i< pos; i++){
        // System.out.println(b[i]);
        // }
        System.out.println(Arrays.toString(b));
    }

    /*
     * 6) Realiza un programa que pida al usuario 9 números naturales
     * y los almacene en un array a, tras ello, introducir todos los
     * números que sean pares en un array b y los que sean
     * impares en un array c, tanto el array b como el array c se
     * tendrán que mostrar por pantalla.
     */

    public static void Ejercicio6() {
        System.out.println("Dime 9 números positivos");
        Scanner sc = new Scanner(System.in);
        int[] a = new int[9];
        for (int i = 0; i < a.length; i++) {
            int num = sc.nextInt();
            a[i] = num;
        }
        int[] b = new int[9];
        int[] c = new int[9];
        int n = 0;
        int m = 0;
        for (int i = 0; i < a.length; i++) {
            if (a[i] % 2 == 0) {
                b[n] = a[i];
                n++;
            } else {
                c[m] = a[i];
                m++;
            }
        }
        // for(int i = 0; i< n; i++){
        // System.out.println(b[i]);
        // }
        // for(int i = 0; i< m; i++){
        // System.out.println(c[i]);
        // }
        System.out.println("Los números pares son: " + Arrays.toString(b));
        System.out.println("Los números impares son: " + Arrays.toString(c));
    }

    /*
     * 7) Escribe un programa que pida 10 números por teclado, los
     * almacene en un array y que luego muestre el máximo valor, el
     * mínimo y las posiciones que ocupan en el array.
     */

    public static void Ejercicio7() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Dime 10 números");
        int[] a = new int[10];
        for (int i = 0; i < a.length; i++) {
            int num = sc.nextInt();
            a[i] = num;
        }

        int minimo = Integer.MAX_VALUE;
        int maximo = Integer.MIN_VALUE;
        int posmin = 0;
        int posmax = 0;
        for (int j = 0; j < a.length; j++) {
            if (a[j] > maximo) {
                maximo = a[j];
                posmax = j;
            }
            if (a[j] < minimo) {
                minimo = a[j];
                posmin = j;
            }
        }
        System.out.println("El array es: " + Arrays.toString(a));
        System.out.println("El máximo es " + maximo + " y está en la posición " + posmax);
        System.out.println("El mínimo es " + minimo + " y está en la posición " + posmin);
    }

    /*
     * 8) Escribe un programa que genere 20 números enteros
     * aleatorios entre 0 y 99 y los almacene en un array. El programa debe crear un
     * nuevo array con los números pares que haya
     * entre esos 20 números. Luego debe mostrar los dos arrays.
     */

    public static void Ejercicio8() {
        Scanner sc = new Scanner(System.in);
        Random random = new Random();

        int[] a = new int[20];
        for (int i = 0; i < a.length; i++) {
            a[i] = random.nextInt(100);
        }
        int[] b = new int[a.length];
        for (int i = 0; i < a.length; i++) {
            if (a[i] % 2 == 0) {
                b[i] = a[i];
            }
        }
        System.out.println("Array normal " + Arrays.toString(a));
        System.out.println("Array con números pares " + Arrays.toString(b));
    }

    /*
     * 9) Realiza un programa que dado un array desordenado lo
     * ordene y lo muestre por consola siguiendo el algoritmo que
     * desees.
     */

    public static void Ejercicio9() {
        System.out.println("Array desordenado");
        int[] a = { 8, 3, 6, 1, 9, 2 };

        for (int i = 0; i < a.length; i++) {
            System.out.println(a[i]);
        }

        for (int i = 0; i < a.length - 1; i++) {

            for (int j = 0; j < a.length - 1 - i; j++) {

                if (a[j] > a[j + 1]) {

                    int aux = a[j];
                    a[j] = a[j + 1];
                    a[j + 1] = aux;

                }
            }
        }
        System.out.println("Array ordenado:");

        for (int i = 0; i < a.length; i++) {
            System.out.println(a[i]);
        }
    }

    /*
     * 10) Haz un programa que genere 20 números enteros del 1 al
     * 50 ambos inclusive y los almacene en un array,
     * posteriormente almacenará en un nuevo array solo los
     * números primos que haya en ese array. Ambos arrays
     * finalmente serán mostrados por consola.
     */

    public static void Ejercicio10() {
        Random random = new Random();

        int[] a = new int[20];
        int[] primos = new int[20];

        int contador = 0;

        for (int i = 0; i < a.length; i++) {
            a[i] = random.nextInt(50) + 1;
        }

        for (int i = 0; i < a.length; i++) {

            boolean primo = true;

            if (a[i] < 2) {
                primo = false;
            }

            for (int j = 2; j < a[i]; j++) {
                if (a[i] % j == 0) {
                    primo = false;
                }
            }

            if (primo == true) {
                primos[contador] = a[i];
                contador++;
            }
        }

        System.out.println("Array original:");

        for (int i = 0; i < a.length; i++) {
            System.out.print(a[i] + " ");
        }

        System.out.println("\nArray de números primos:");

        for (int i = 0; i < contador; i++) {
            System.out.print(primos[i] + " ");
        }
    }

    /*
     * 11) Realiza un programa que dado un array bidimensional, lo
     * muestre por pantalla con la siguiente estructura:
     * 1 2 3
     * 4 5 6
     * 4 5 3
     * 4 2 1
     */

    public static void Ejercicio11() {
        int[][] a = {
                { 1, 2, 3 },
                { 4, 5, 6 },
                { 4, 5, 3 },
                { 4, 2, 1 }
        };

        for (int i = 0; i < a.length; i++) {
            for (int j = 0; j < a[i].length; j++) {
                System.out.print(a[i][j] + "\t");
            }
            System.out.println();
        }
        System.out.println(Arrays.deepToString(a));
    }

    /*
     * 12) Realiza un programa que dado un array bidimensional lo
     * rellene de números enteros aleatorios del 2 al 12 (ambos
     * inclusive)
     */

    public static void Ejercicio12() {
        Random random = new Random();

        int[][] a = new int[2][3];

        for (int i = 0; i < a.length; i++) {
            for (int j = 0; j < a[i].length; j++) {
                a[i][j] = random.nextInt(11) + 2;
            }
        }

        for (int i = 0; i < a.length; i++) {
            for (int j = 0; j < a[i].length; j++) {
                System.out.print(a[i][j] + "\t");
            }
            System.out.println();
        }

        System.out.println(Arrays.deepToString(a));
    }

    /*
     * 13) Realiza un programa que inserte en un array bidimensional
     * de 3x3 de números enteros, compuesto solamente por 0, tres
     * valores 1 en una posición aleatoria, no pueden solaparse, es decir,
     * ocupar la misma casilla alguno de los tres valores,
     * después muestra por pantalla el contenido del array.
     */

    public static void Ejercicio13() {
        Random random = new Random();

        int[][] a = new int[3][3];

        int contador = 0;

        while (contador < 3) {

            int fila = random.nextInt(3);
            int columna = random.nextInt(3);

            if (a[fila][columna] == 0) {
                a[fila][columna] = 1;
                contador++;
            }
        }

        for (int i = 0; i < a.length; i++) {
            for (int j = 0; j < a[i].length; j++) {
                System.out.print(a[i][j] + "\t");
            }
            System.out.println();
        }

        System.out.println(Arrays.deepToString(a));
    }

    /*
     * 14) Realiza un programa que pida al usuario el tamaño en las
     * dos dimensiones (X e Y) de un array bidimensional, construya
     * un array bidimensional (con esas dimensiones) con todas las
     * posiciones con el valor 0 y lo muestre por pantalla.
     * Posteriormente se va introducir en el array el valor 1 en todas
     * las posiciones exceptuando las que estén en los bordes
     * exteriores del array, ejemplo:
     * 0 0 0
     * 0 1 0
     * 0 1 0
     * 0 0 0
     */

    public static void Ejercicio14() {
        Random random = new Random();
        Scanner sc = new Scanner(System.in);
        int x = random.nextInt(20) + 2;
        int y = random.nextInt(20) + 2;

        int[][] a = new int[x][y];

        for (int i = 0; i < a.length; i++) {
            for (int j = 0; j < a[i].length; j++) {
                System.out.print(a[i][j] + "\t");
            }
            System.out.println();
        }
        System.out.println();
        for (int i = 1; i < a.length - 1; i++) {
            for (int j = 1; j < a[i].length - 1; j++) {
                a[i][j] = 1;
            }
        }
        System.out.println("Modificación");
        for (int i = 0; i < a.length; i++) {
            for (int j = 0; j < a[i].length; j++) {
                System.out.print(a[i][j] + "\t");
            }
            System.out.println();
        }

    }

    /*
     * 15) Realiza un programa que inserte en un array bidimensional
     * de 5x5 de números enteros, compuesto solamente por 0, tres
     * valores 1 de manera aleatoria, no pueden solaparse, es decir,
     * ocupar la misma casilla alguno de los tres valores, ni pueden
     * estar en casillas contiguas vertical u horizontalmente
     * (diagonalmente sí) después muestra por pantalla el contenido
     * del array.
     */

    public static void Ejercicio15() {
        Random random = new Random();
        int[][] a = new int[5][5];
        int contador = 0;

        for (int i = 0; i < a.length; i++) {
            for (int j = 0; j < a[i].length; j++) {
                System.out.print(a[i][j] + "\t");
            }
            System.out.println();
        }
        System.out.println();

        while (contador < 3) {
            int fila = random.nextInt(5);
            int columna = random.nextInt(5);

            if (a[fila][columna] == 0) {
                boolean valido = true;

                // Casilla de arriba
                if (fila > 0 && a[fila - 1][columna] == 1) {
                    valido = false;
                }
                // Casilla de abajo
                if (fila < 4 && a[fila + 1][columna] == 1) {
                    valido = false;
                }
                // Casilla de la izquierda
                if (columna > 0 && a[fila][columna - 1] == 1) {
                    valido = false;
                }
                // Casilla de la derecha
                if (columna < 4 && a[fila][columna + 1] == 1) {
                    valido = false;
                }

                if (valido == true) {
                    a[fila][columna] = 1;
                    contador++;
                }
            }
        }

        for (int i = 0; i < a.length; i++) {
            for (int j = 0; j < a[i].length; j++) {
                System.out.print(a[i][j] + "\t");
            }
            System.out.println();
        }

    }

    /*
     * 16) Realiza un programa en donde dado un array bidimensional
     * de tamaño 5x5 (con las posiciones con el valor 0) el usuario
     * puede introducir los números que él desee uno a uno, hasta
     * que introduzca la letra n. Cada vez que el usuario introduzca
     * un número se le mostrará el contenido del array. Ejemplo:
     */

    public static void Ejercicio16(){
        Scanner sc = new Scanner(System.in);
        int[][] a = new int[5][5];
        for (int i = 0; i < a.length; i++) {
            for (int j = 0; j < a[i].length; j++) {
                System.out.print(a[i][j] + "\t");
            }
            System.out.println();
        }
        
        String respuesta;
        do{
            System.out.print("Introduce el número"+ "\t");
            int numero = sc.nextInt();
            System.out.print("Introduce el número en la fila (0-4)"+ "\t");
            int fila = sc.nextInt();
            System.out.print("Introduce el número en la columna (0-4)"+ "\t");
            int columna = sc.nextInt();

            a[fila][columna] = numero;

            for (int i = 0; i < a.length; i++) {
                for (int j = 0; j < a[i].length; j++) {
                 System.out.print(a[i][j] + "\t");
                }
                System.out.println();
            }
            System.out.println();
            System.out.print("¿Continuar? (s/n)");
            sc.nextLine();
            respuesta = sc.nextLine().toLowerCase();
                
        }while(!respuesta.equals("n"));

    }
}
