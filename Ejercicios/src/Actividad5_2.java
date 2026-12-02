import java.util.Scanner;
import java.util.Arrays;
import java.util.Random;

public class Actividad5_2 {
    public static void main(String[] args) {
        // Ejercicio5();
        // Ejercicio6();
        // Ejercicio7();
        // Ejercicio8();
        // Ejercicio9();
        // Ejercicio10();
        // Ejercicio2_1();
        // Ejercicio2_2();
        // Ejercicio2_3();
        // Ejercicio2_4();
        // Ejercicio3_1();
        // Ejercicio3_2();
        //Ejercicio3_3();
        Ejercicio3_4();
    }

    /*
     * Ejercicio 5 Programa que declare tres vectores: `vector1`, `vector2` y
     * `vector3` de cinco enteros cada uno.
     * Pide valores para `vector1` y `vector2` por teclado y calcula `vector3` como
     * la suma de los dos anteriores
     * (`vector3 = vector1 + vector2`).
     */

    public static void Ejercicio5() {
        Scanner sc = new Scanner(System.in);
        int[] vector1 = new int[5];
        int[] vector2 = new int[5];
        int[] vector3 = new int[5];

        for (int i = 0; i < vector1.length; i++) {
            System.out.println("Dime el valor " + i + " para el vector 1" + ":");
            vector1[i] = sc.nextInt();
            System.out.println("Dime el valor " + i + " para el vector 2" + ":");
            vector2[i] = sc.nextInt();
        }

        for (int i = 0; i < vector1.length; i++) {
            vector3[i] = vector1[i] + vector2[i];
        }
        System.out.println(Arrays.toString(vector3));

    }

    /*
     * Ejercicio 6
     * Queremos guardar los nombres y las edades de los alumnos de un curso.
     * Realiza un programa que introduzca el nombre y la edad de cada alumno.
     * El proceso de lectura de datos terminará cuando se introduzca como nombre un
     * asterisco (`*`).
     * Al finalizar se mostrará:
     * Todos los alumnos que son **mayores de edad**.
     * El/los alumno/s de **mayor edad** .
     */

    public static void Ejercicio6() {
        Scanner sc = new Scanner(System.in);
        String[] alumnos = new String[100];
        int[] edades = new int[100];
        int contadorAlumnos = 0;
        int contadorEdades = 0;
        boolean salir = false;
        int maximo = Integer.MIN_VALUE;

        while (!salir) {
            System.out.println("Introduca el nombre");
            String nombre = sc.nextLine();
            if (!nombre.equals("*")) {
                System.out.println("Introduca la edad");
                int edad = sc.nextInt();
                sc.nextLine();
                alumnos[contadorAlumnos] = nombre;
                edades[contadorEdades] = edad;
                contadorAlumnos++;
                contadorEdades++;
            } else {
                salir = true;
            }

        }

        for (int i = 0; i < contadorEdades; i++) {
            if (edades[i] >= 18) {
                System.out.println(alumnos[i] + " es mayor de edad porque tiene " + edades[i]);
            }
        }
        for (int i = 0; i < edades.length; i++) {
            if (maximo < edades[i]) {
                maximo = edades[i];
            }
        }
        for (int i = 0; i < contadorEdades; i++) {
            if (edades[i] == maximo) {
                System.out.println(alumnos[i] + " tiene la edad máxima porque tiene " + edades[i]);
            }
        }
    }

    /*
     * Ejercicio 7 Queremos guardar la temperatura mínima y máxima de 5 días.
     * Realiza un programa que ofrezca la siguiente información: * La temperatura
     * media de cada día ⚖️. * Los días con la temperatura más baja . * Se lee una
     * temperatura por teclado y se muestran los días cuya temperatura máxima
     * coincide con ella. Si no existe ningún día, se muestra un mensaje
     * informativo.
     */

    public static void Ejercicio7() {
        Scanner sc = new Scanner(System.in);
        int[][] temperaturas = new int[7][2];
        String[] diaSemana = { "Lunes", "Martes", "Miércoles", "Jueves", "Viernes", "Sábado", "Domingo" };
        for (int i = 0; i < temperaturas.length; i++) {
            System.out.println("Introduzca la temperatura mínima del día " + diaSemana[i]);
            int tempMinima = sc.nextInt();
            System.out.println("Introduzca la temperatura máxima del día " + diaSemana[i]);
            int tempMaxima = sc.nextInt();
            temperaturas[i][0] = tempMinima;
            temperaturas[i][1] = tempMaxima;
        }

        int tempMinima = temperaturas[0][0];
        for (int i = 0; i < temperaturas.length; i++) {
            if (temperaturas[i][0] < tempMinima) {
                tempMinima = temperaturas[i][0];
            }
        }
        int tempMaxima = temperaturas[0][1];
        for (int i = 0; i < temperaturas.length; i++) {
            if (temperaturas[i][1] > tempMaxima) {
                tempMaxima = temperaturas[i][1];
            }
        }
        System.out.println("Introduzca una temperatura");
        int tempTeclado = sc.nextInt();
        boolean controlMax = false;
        for (int i = 0; i < temperaturas.length; i++) {
            int tempTotalDia = 0;
            for (int j = 0; j < temperaturas[i].length; j++) {
                tempTotalDia = tempTotalDia + temperaturas[i][j];
            }

            int tempMedia = tempTotalDia / 2;
            System.out.println("La temperatura media del " + diaSemana[i] + " es " + tempMedia);

            if (temperaturas[i][0] == tempMinima) {
                System.out.println("El día " + diaSemana[i] + " tiene temperatura mínima");
            }

            if (temperaturas[i][1] == tempMaxima && temperaturas[i][1] == tempTeclado) {
                System.out
                        .println("El día " + diaSemana[i] + " tiene temperatura máxima y coincide con la del teclado");
                controlMax = true;
            }
        }

        if (!controlMax) {
            System.out.println("Ningún día tiene temperatura máxima que coincida con la del teclado");
        }
    }

    /*
     * Ejercicio 8
     * Diseña el algoritmo para un programa que:
     * 1. Cree una tabla bidimensional (matriz) de 5x5 llamada `matriz`.
     * 2. Cargue la tabla con valores numéricos enteros.
     * 3. **Sume todos los elementos de cada fila y todos los elementos de cada
     * columna**, visualizando los resultados en pantalla.
     */

    public static void Ejercicio8() {
        int[][] matriz = new int[5][5];
        Random random = new Random();
        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz[i].length; j++) {
                matriz[i][j] = random.nextInt(99) + 1;
                System.out.print(matriz[i][j] + "\t");
            }
            System.out.println();
        }

        for (int i = 0; i < matriz.length; i++) {
            int sumaFila = 0;
            for (int j = 0; j < matriz[i].length; j++) {
                sumaFila = sumaFila + matriz[i][j];
            }
            System.out.println("La suma de las fila " + i + " es " + sumaFila);
        }
        for (int j = 0; j < matriz.length; j++) {
            int sumaColumna = 0;
            for (int i = 0; i < matriz.length; i++) {
                sumaColumna = sumaColumna + matriz[i][j];
            }
            System.out.println("La suma de las columna " + j + " es " + sumaColumna);
        }

    }

    /*
     * Ejercicio 9
     * Diseña el algoritmo para un programa que:
     * 1. Cree una tabla bidimensional de 5x5 llamada `diagonal`.
     * 2. Cargue la tabla de forma que los componentes de la **diagonal principal**
     * tomen
     * el valor `1` y el resto el valor `0`.
     * 3. Muestre el contenido de la tabla en pantalla.
     */

    public static void Ejercicio9() {
        int[][] diagonal = new int[5][5];
        for (int i = 0; i < diagonal.length; i++) {
            for (int j = 0; j < diagonal[i].length; j++) {
                if (i == j) {
                    diagonal[i][j] = 1;
                } else {
                    diagonal[i][j] = 0;
                }
                System.out.print(diagonal[i][j] + "\t");
            }
            System.out.println();
        }
    }

    /*
     * Ejercicio 10
     * Diseña el algoritmo para un programa que:
     * 1. Cree una tabla bidimensional de 5x15 llamada `marco`.
     * 2. Cargue la tabla con ceros y unos para que se dibuje un **marco**. El valor
     * `1`
     * debe ocupar las posiciones más externas, y el resto de los elementos (`0`)
     * deben
     * quedar en el interior.
     * 3. Visualice el contenido de la matriz en pantalla, que debería tener este
     * aspecto:
     * ```
     * 111111111111111
     * 100000000000001
     * 100000000000001
     * 100000000000001
     * 111111111111
     */

    public static void Ejercicio10() {
        int[][] marco = new int[5][15];
        for (int i = 0; i < marco.length; i++) {
            for (int j = 0; j < marco[i].length; j++) {
                marco[i][j] = 1;

            }

        }
        for (int i = 1; i < marco.length - 1; i++) {
            for (int j = 1; j < marco[i].length - 1; j++) {
                marco[i][j] = 0;
            }
        }
        for (int i = 0; i < marco.length; i++) {
            for (int j = 0; j < marco[i].length; j++) {
                System.out.print(marco[i][j] + "\t");
            }
            System.out.println();
        }

    }

    /* # UT05. Bloque 2. Desafios avanzados con Arrays */

    /*
     * Ejercicio 1
     * Crea un programa que genere un arreglo (vector) de tamaño N con **números
     * aleatorios que no se repitan entre sí**. El rango de los números y el tamaño
     * N los
     * puedes definir tú.
     * Pista: Cuando generes un número, tendrás que comprobar si ya existe en el
     * array
     * antes de añadirlo.*
     */

    public static void Ejercicio2_1() {
        Random random = new Random();
        int[] vector = new int[5];
        int pos = 0;
        while (pos < vector.length) {
            int num = random.nextInt(100) + 1;
            boolean existe = false;
            for (int i = 0; i < pos; i++) {
                if (vector[i] == num) {
                    existe = true;
                    break;
                }
            }
            if (!existe) {
                vector[pos] = num;
                pos++;
            }
        }
        System.out.print(Arrays.toString(vector));

    }

    /*
     * Ejercicio 2
     * De una empresa de transporte se quiere guardar el nombre de los conductores
     * que
     * tiene, y los kilómetros que conducen cada día de la semana.
     * Para guardar esta información, se van a utilizar dos arreglos:
     * `nombre`: Un vector para guardar los nombres de los conductores.
     * `kms`: Una tabla (matriz) para guardar los kilómetros que realizan cada día
     * de
     * la semana (por ejemplo, 5 conductores y 7 días).
     * El programa debe generar un nuevo vector llamado `totalKms` con los
     * kilómetros
     * totales que realiza cada conductor durante la semana. Al finalizar, se debe
     * mostrar
     * una lista con los nombres de los conductores y, al lado, el total de
     * kilómetros que
     * ha realizado cada uno.
     */

    public static void Ejercicio2_2() {
        String[] nombre = { "Juan", "Pedro", "María", "Ana", "Luis" };
        int[][] kms = new int[5][7];
        Random random = new Random();
        for (int i = 0; i < kms.length; i++) {
            for (int j = 0; j < kms[i].length; j++) {
                kms[i][j] = random.nextInt(100) + 1;
            }
        }
        int[] totalkms = new int[5];
        for (int i = 0; i < totalkms.length; i++) {
            for (int j = 0; j < kms[i].length; j++) {
                totalkms[i] += kms[i][j];
            }
        }
        for (int i = 0; i < nombre.length; i++) {
            System.out.println(nombre[i] + " ha conducido " + totalkms[i] + " kilómetros.");
        }
    }

    /*
     * Ejercicio 3
     * Crea un programa que lea los precios de 5 artículos y las cantidades vendidas
     * por
     * una empresa en sus 4 sucursales. El programa debe informar:
     * Las cantidades **totales de cada artículo** vendido (sumando todas las
     * sucursales).
     * La cantidad total de artículos vendidos en la **sucursal 2**.
     * La cantidad del **artículo 3** que se vendió en la **sucursal 1**.
     * La **recaudación total** de cada sucursal .
     * La **recaudación total** de la empresa (sumando todas las sucursales).
     * La sucursal de **mayor recaudación** 🏢.
     */

    public static void Ejercicio2_3() {
        int[] precios = new int[5];
        int[][] cantidades = new int[4][5];

        Random random = new Random();

        for (int i = 0; i < precios.length; i++) {
            precios[i] = random.nextInt(100) + 1;
        }

        for (int i = 0; i < cantidades.length; i++) {
            for (int j = 0; j < cantidades[i].length; j++) {
                cantidades[i][j] = random.nextInt(100) + 1;
            }
        }

        int totalSucursal2 = 0;
        int totalArticulo3Sucursal1 = 0;
        int recaudacionTotalEmpresa = 0;
        int sucursalMayorRecaudacion = 0;
        int mayorRecaudacion = 0;

        for (int j = 0; j < precios.length; j++) {
            int totalArticulo = 0;

            for (int i = 0; i < cantidades.length; i++) {
                totalArticulo += cantidades[i][j];
            }

            System.out.println("El artículo " + (j + 1) + " se vendió un total de " + totalArticulo + " unidades.");
        }

        for (int i = 0; i < cantidades.length; i++) {

            int recaudacionSucursal = 0;

            for (int j = 0; j < cantidades[i].length; j++) {

                if (i == 1) {
                    totalSucursal2 += cantidades[i][j];
                }

                if (i == 0 && j == 2) {
                    totalArticulo3Sucursal1 = cantidades[i][j];
                }

                recaudacionSucursal += cantidades[i][j] * precios[j];
            }

            System.out.println(
                    "La recaudación total de la sucursal " + (i + 1) + " es " + recaudacionSucursal + " euros.");

            recaudacionTotalEmpresa += recaudacionSucursal;

            if (recaudacionSucursal > mayorRecaudacion) {
                mayorRecaudacion = recaudacionSucursal;
                sucursalMayorRecaudacion = i + 1;
            }
        }

        System.out.println("La sucursal 2 vendió un total de " + totalSucursal2 + " unidades.");

        System.out.println("La sucursal 1 vendió un total de " + totalArticulo3Sucursal1 + " unidades del artículo 3.");

        System.out.println("La recaudación total de la empresa es " + recaudacionTotalEmpresa + " euros.");

        System.out.println("La sucursal de mayor recaudación es la " + sucursalMayorRecaudacion
                + " con una recaudación de " + mayorRecaudacion + " euros.");

    }

    /*
     * Ejercicio 4 Crear un programa de ordenador para gestionar los resultados de
     * la **quiniela de fútbol**.
     * Para ello vamos a utilizar dos tablas (matrices) de 15 filas (una por
     * partido):
     * `equipos`: Una tabla de cadenas de texto de 15x2 donde se guarda el nombre
     * del equipo local y el visitante de cada partido.
     * `resultados`: Una tabla de enteros de 15x2 donde se guardan los goles de cada
     * equipo.
     * La primera columna corresponde al equipo local y la segunda al visitante.
     * El programa irá pidiendo por teclado los nombres de los equipos de cada uno
     * de los 15 partidos y el resultado (goles del equipo 1 y goles del equipo 2).
     * A continuación, se imprimirá la quiniela completa de esa jornada de forma
     * clara y ordenada. 🥅
     */

    public static void Ejercicio2_4() {
        Scanner sc = new Scanner(System.in);
        String[][] equipos = new String[15][2];
        int[][] resultados = new int[15][2];
        for (int i = 0; i < equipos.length; i++) {
            for (int j = 0; j < equipos[i].length; j++) {
                if (j == 0) {
                    System.out.println("Introduzca el nombre del equipo local del partido " + (i + 1));
                    equipos[i][j] = sc.nextLine();
                    System.out.println("Introduzca los goles del equipo local del partido " + (i + 1));
                    resultados[i][j] = sc.nextInt();
                    sc.nextLine();
                } else {
                    System.out.println("Introduzca el nombre del equipo visitante del partido " + (i + 1));
                    equipos[i][j] = sc.nextLine();
                    System.out.println("Introduzca los goles del equipo visitante del partido " + (i + 1));
                    resultados[i][j] = sc.nextInt();
                    sc.nextLine();
                }
            }
        }
        for (int i = 0; i < equipos.length; i++) {
            System.out.println("Partido " + (i + 1) + ": " + equipos[i][0] + " " + resultados[i][0] + " - "
                    + resultados[i][1] + " " + equipos[i][1]);
        }
    }

    /*
     * BLOQUE 3
     * Ejercicio 1: Matriz de Sumas Parciales Escribe un programa que genere al azar
     * **20 números enteros** comprendidos entre 0 y 9. Estos números se deben
     * introducir en una matriz de **4 filas por 5 columnas**. El reto es que la
     * matriz final debe tener una fila y una columna más para almacenar las **sumas
     * parciales**. * La última columna guardará la suma de cada fila. * La última
     * fila guardará la suma de cada columna. * La celda de la esquina inferior
     * derecha almacenará la **suma total** de todos los números. > La fila y
     * columna extra pueden estar presentes en la construcción de la matriz.
     */

    public static void Ejercicio3_1() {
        int[][] matriz = new int[4][5];
        int[][] matrizSuma = new int[5][6];
        Random random = new Random();
        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz[i].length; j++) {
                matriz[i][j] = random.nextInt(10);
            }
        }
        int sumaTotal = 0;
        for (int i = 0; i < matriz.length; i++) {
            int sumafila = 0;
            for (int j = 0; j < matriz[i].length; j++) {
                matrizSuma[i][j] = matriz[i][j];
                sumafila += matriz[i][j];
                sumaTotal += matriz[i][j];
            }
            matrizSuma[i][matriz[i].length] = sumafila;
        }
        for (int j = 0; j < matriz[0].length; j++) {
            int sumacolumna = 0;
            for (int i = 0; i < matriz.length; i++) {
                sumacolumna += matriz[i][j];
            }
            matrizSuma[matriz.length][j] = sumacolumna;
        }

        matrizSuma[4][5] = sumaTotal;

        for (int i = 0; i < matrizSuma.length; i++) {
            for (int j = 0; j < matrizSuma[i].length; j++) {
                System.out.print(matrizSuma[i][j] + "\t");
            }
            System.out.println();
        }
    }
    /*
     * Ejercicio 2: Filtrando por el Último Dígito Crea un programa que haga lo
     * siguiente:
     * 1. Pide al usuario un tamaño para un array de números.
     * 2. Rellena el array con números aleatorios entre 1 y 300.
     * 3. Pide al usuario que introduzca un **dígito** (de 0 a 9).
     * 4. Busca en el array todos los números que **acaben en ese dígito** y
     * guárdalos en un nuevo array.
     * 5. Finalmente, muestra el array con los números encontrados.
     * Por ejemplo, si el usuario elige el dígito `5`, el programa podría encontrar
     * números como `25`, `155`, `85`, etc.
     */

    public static void Ejercicio3_2() {
        Scanner sc = new Scanner(System.in);
        Random random = new Random();
        System.out.println("Introduce el tamaño del array:");
        int tamaño = sc.nextInt();
        int[] numeros = new int[tamaño];
        for (int i = 0; i < numeros.length; i++) {
            numeros[i] = random.nextInt(300) + 1;
        }
        System.out.println("Introduce un digito del 0 al 9");
        int digito = sc.nextInt();
        int[] aux = new int[0];
        for (int i = 0; i < numeros.length; i++) {
            if (numeros[i] % 10 == digito) {
                aux = Arrays.copyOf(aux, aux.length + 1);
                aux[aux.length - 1] = numeros[i];
            }
        }
        System.out.println(Arrays.toString(aux));
    }

    /*
     * Ejercicio 3: Inserción y Desplazamiento Crea un array de 20 elementos,
     * inicialmente vacío. El programa pedirá al usuario que introduzca números por
     * teclado. La mecánica es la siguiente: * Cada nuevo número introducido se
     * colocará en la **posición 0** del array. * Esto obliga a que todos los
     * elementos que ya estaban en el array se **desplacen una posición a la
     * derecha**. Cuando el usuario introduzca el número `0`, el programa finalizará
     * y mostrará el contenido útil del array (todos los números que se han
     * introducido). **Ejemplo de ejecución:** 0. Estado inicial: Array vacío `[0,
     * 0, 0, 0, 0, 0, 0, 0, 0, 0]` 1. Introduces `5` -> Array: `[5, 0, 0, 0, 0, 0,
     * 0, 0, 0, 0]` 2. Introduces `12` -> Array: `[12, 5, 0, 0, 0, 0, 0, 0, 0, 0]`
     * (el 5 se desplaza a la derecha) 3. Introduces `8` -> Array: `[8, 12, 5, 0, 0,
     * 0, 0, 0, 0, 0]` (el 12 y el 5 se desplazan) 4. Introduces `0` -> Fin. El
     * programa muestra: `[8, 12, 5, 0, 0, 0, 0, 0, 0, 0]`
     */

    public static void Ejercicio3_3() {
        Scanner sc = new Scanner(System.in);
        int[] array = new int[5];
        for (int i = 0; i < array.length; i++) {
            System.out.println("Dime un número");
            int numero = sc.nextInt();
            if (numero == 0) {
                break;
            }
            for (int j = array.length - 1; j > 0; j--) {
                array[j] = array[j - 1];
            }
            array[0] = numero;
        }
        for (int i = 0; i < array.length; i++) {
            System.out.print(array[i] + "\t");
        }
    }
    /*
     * Ejercicio 4: Simulación Iterativa Crea un array de **150 números aleatorios**
     * comprendidos entre 5 y 10. El programa pedirá por teclado un **número de
     * iteraciones**. Debes recorrer el array y actualizar el valor de cada celda
     * según la siguiente regla: el nuevo valor de una celda será la suma del valor
     * de la celda **anterior** más el valor de la celda **siguiente**. > Realiza
     * una copia del array original, utilizando la función del copia de arrays
     * (clase Arrays). **¡Cuidado!** La primera y la última celda no se pueden
     * actualizar porque no tienen dos "vecinos". Además, para que los cálculos sean
     * correctos, deberás usar los valores originales del array en cada iteración,
     * no los que ya has modificado. **Ejemplo visual (con un array pequeño de 5
     * elementos):**Array inicial: `[6, 8, 5, 7, 9]` **Iteración 1:** - Celda 0 (6):
     * Se mantiene (no tiene anterior). - Celda 1: Nuevo valor = Celda 0 (original)
     * + Celda 2 (original) = 6 + 5 = `11` - Celda 2: Nuevo valor = Celda 1
     * (original) + Celda 3 (original) = 8 + 7 = `15` - Celda 3: Nuevo valor = Celda
     * 2 (original) + Celda 4 (original) = 5 + 9 = `14` - Celda 4 (9): Se mantiene
     * (no tiene siguiente). Array resultante: `[6, 11, 15, 14, 9]`
     */

    public static void Ejercicio3_4(){
        Scanner sc = new Scanner(System.in);
        int[] array = new int[5];
        int[] aux = new int[0];
        Random random = new Random();
        for (int i = 0; i < array.length; i++) {
            array[i] = random.nextInt(6) + 5;
        }
        for (int i = 0; i < array.length; i++) {
            System.out.print(array[i] + "\t");
        }
        System.out.println();
        System.out.println("Introduce el número de iteraciones");
        int iteraciones = sc.nextInt();
        for (int i = 0; i < iteraciones; i++) {
            aux = Arrays.copyOf(array, array.length);
            for (int j = 1; j < array.length - 1; j++) {
                array[j] = aux[j - 1] + aux[j + 1];
                 
            }
        }
        System.out.println("Array resultante:");
        System.out.println(Arrays.toString(array));
    }
}
