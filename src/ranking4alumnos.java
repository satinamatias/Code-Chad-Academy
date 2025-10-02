import java.util.Scanner;

public class ranking4alumnos {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int alumnos = 4;
        int pruebas = 5;
        int[][] notasClase = new int[alumnos][pruebas];

        // Ingreso de notas (solo 3 primeras)
        System.out.println("=== Ranking entre " + alumnos + " alumnos ===");
        for (int i = 0; i < alumnos; i++) {
            System.out.println("Ingrese las 3 primeras notas del alumno " + (i + 1) + ":");
            for (int j = 0; j < 3; j++) {
                System.out.print("Prueba " + (j + 1) + ": ");
                notasClase[i][j] = sc.nextInt();
            }

            // Cálculo de nota 4
            if (notasClase[i][1] < 60) {
                notasClase[i][3] = 100;
            } else {
                notasClase[i][3] = notasClase[i][1];
            }

            // Cálculo de nota 5
            if (notasClase[i][0] + notasClase[i][2] > 150) {
                notasClase[i][4] = 95;
            } else {
                notasClase[i][4] = 70;
            }
        }

        // 1. Promedio más alto
        double mejorPromedio = -1;
        int alumnoMejor = -1;
        for (int i = 0; i < alumnos; i++) {
            int suma = 0;
            for (int j = 0; j < pruebas; j++) {
                suma += notasClase[i][j];
            }
            double promedio = (double) suma / pruebas;
            if (promedio > mejorPromedio) {
                mejorPromedio = promedio;
                alumnoMejor = i;
            }
        }
        System.out.println("\nAlumno " + (alumnoMejor + 1) +
                " tuvo el mejor promedio: " + mejorPromedio);

        // 2. Más regular (menor diferencia entre nota máxima y mínima)
        double menorDesviacion = Double.MAX_VALUE;
        int alumnoRegular = -1;
        for (int i = 0; i < alumnos; i++) {
            int max = Integer.MIN_VALUE;
            int min = Integer.MAX_VALUE;
            for (int j = 0; j < pruebas; j++) {
                if (notasClase[i][j] > max) max = notasClase[i][j];
                if (notasClase[i][j] < min) min = notasClase[i][j];
            }
            int desviacion = max - min;
            if (desviacion < menorDesviacion) {
                menorDesviacion = desviacion;
                alumnoRegular = i;
            }
        }
        System.out.println("Alumno " + (alumnoRegular + 1) +
                " fue el más regular (desviación: " + menorDesviacion + ")");

        // 3. Peor en la tercera prueba
        int peorNota = Integer.MAX_VALUE;
        int alumnoPeor3 = -1;
        for (int i = 0; i < alumnos; i++) {
            if (notasClase[i][2] < peorNota) { // índice 2 = prueba 3
                peorNota = notasClase[i][2];
                alumnoPeor3 = i;
            }
        }
        System.out.println("Alumno " + (alumnoPeor3 + 1) +
                " tuvo la peor nota en la 3ra prueba: " + peorNota);

        // Mostrar notas finales de todos los alumnos
        System.out.println("\n=== Notas finales de los alumnos ===");
        for (int i = 0; i < alumnos; i++) {
            System.out.print("Alumno " + (i + 1) + ": ");
            for (int j = 0; j < pruebas; j++) {
                System.out.print(notasClase[i][j] + (j < pruebas - 1 ? " - " : ""));
            }
            System.out.println();
        }

        sc.close();
    }
}
