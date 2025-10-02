import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // PARTE 1: Notas de un alumno
        int[] notas = new int[5];

        System.out.println("Ingrese las primeras 3 notas del alumno:");
        for (int i = 0; i < 3; i++) {
            System.out.print("Nota " + (i + 1) + ": ");
            notas[i] = sc.nextInt();
        }

        // Nota 4
        if (notas[1] < 60) {
            notas[3] = 100;
        } else {
            notas[3] = notas[1];
        }

        // Nota 5
        if (notas[0] + notas[2] > 150) {
            notas[4] = 95;
        } else {
            notas[4] = 70;
        }

        System.out.println("\nNotas finales del alumno:");
        for (int i = 0; i < notas.length; i++) {
            System.out.println("Prueba " + (i + 1) + ": " + notas[i]);
        }

        // PARTE 2: Evaluaciones

        //  1. Verificar si aprobó todas:
        int aprobadas = 0;
        for (int nota : notas) if (nota >= 60) aprobadas++;

        if (aprobadas == notas.length) {
            System.out.println("Resultado: Aprobaste todas. ¡Backend Sensei!");
        } else if (aprobadas == 0) {
            System.out.println("Resultado: No aprobaste ninguna. ¡Sos un clon de frontend!");
        } else {
            System.out.println("Resultado: Algunas aprobadas. Sos un refactor en progreso.");
        }

        // 2. Prueba más inconsistente:
        int mayorSalto = 0;
        int indiceSalto = -1;
        for (int i = 0; i < notas.length - 1; i++) {
            int diferencia = Math.abs(notas[i] - notas[i + 1]);
            if (diferencia > mayorSalto) {
                mayorSalto = diferencia;
                indiceSalto = i;
            }
        }
        System.out.println("Mayor salto fue de " + mayorSalto +
                " puntos entre la prueba " + (indiceSalto + 1) +
                " y la prueba " + (indiceSalto + 2) + ".");

        // 3. Bonus por progreso
        boolean progresivo = true;
        for (int i = 0; i < notas.length - 1; i++) {
            if (notas[i] >= notas[i + 1]) {
                progresivo = false;
                break;
            }
        }
        if (progresivo) {
            System.out.println("¡Nivel PROGRESIVO! Sos un Stone Chad en crecimiento 📈");
        }

        // 4. Mostrar notas ordenadas (sin usar sort):
        int[] ordenadas = notas.clone();
        for (int i = 0; i < ordenadas.length - 1; i++) {
            for (int j = 0; j < ordenadas.length - 1 - i; j++) {
                if (ordenadas[j] < ordenadas[j + 1]) {
                    int temp = ordenadas[j];
                    ordenadas[j] = ordenadas[j + 1];
                    ordenadas[j + 1] = temp;
                }
            }
        }
        System.out.print("Notas ordenadas de mayor a menor: ");
        for (int n : ordenadas) System.out.print(n + " ");
        System.out.println();

        // 5. Evaluacion final por nivel
        int total = 0;
        for (int n : notas) total += n;

        System.out.println("Total acumulado = " + total);
        if (total < 250) {
            System.out.println("Normie total 😢");
        } else if (total < 350) {
            System.out.println("Soft Chad");
        } else if (total < 450) {
            System.out.println("Chad");
        } else {
            System.out.println("Stone Chad definitivo 💪");
        }
    }
}
