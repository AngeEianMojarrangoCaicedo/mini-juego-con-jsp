import javax.swing.JOptionPane;

public class Main {
    public static void main(String[] args) {


        int cantidad = 0;
        while (cantidad < 5 || cantidad > 15) {
            String entrada = JOptionPane.showInputDialog(
                    "Ingrese la cantidad de puntajes a registrar (5 a 15):"
            );
            if (entrada == null) return;

            try {
                cantidad = Integer.parseInt(entrada);
            } catch (Exception e) {
                cantidad = 0;
            }
        }

        int[] puntajes = new int[cantidad];


        for (int i = 0; i < cantidad; i++) {
            int p = -1;

            while (p < 0 || p > 100) {
                String entrada = JOptionPane.showInputDialog(
                        "Ingrese el puntaje " + (i + 1) + " (0 a 100):"
                );
                if (entrada == null) return;

                try {
                    p = Integer.parseInt(entrada);
                } catch (Exception e) {
                    p = -1;
                }
            }
            puntajes[i] = p;
        }


        int mayor = puntajes[0];
        int menor = puntajes[0];
        int suma = 0;
        int conteo90 = 0;

        for (int i = 0; i < cantidad; i++) {
            int p = puntajes[i];

            if (p > mayor) mayor = p;
            if (p < menor) menor = p;

            suma += p;

            if (p >= 90) conteo90++;
        }

        double promedio = (double) suma / cantidad;

        JOptionPane.showMessageDialog(null,
                "RESULTADOS:\n" +
                        "Puntaje más alto: " + mayor + "\n" +
                        "Puntaje más bajo: " + menor + "\n" +
                        "Promedio general: " + promedio + "\n" +
                        "Cantidad de puntajes >= 90: " + conteo90
        );
        String opcion = "";

        while (!opcion.equals("4")) {

            opcion = JOptionPane.showInputDialog(
                    "---- MENÚ DE OPCIONES ----\n" +
                            "1. Ver todos los puntajes\n" +
                            "2. Ver puntajes aprobados (>= 60)\n" +
                            "3. Ver puntajes reprobados (< 60)\n" +
                            "4. Salir\n" +
                            "Seleccione una opción:"
            );

            if (opcion == null) return;

            if (opcion.equals("1")) {
                String lista = "Todos los puntajes:\n";
                for (int i = 0; i < cantidad; i++) {
                    lista += puntajes[i] + "\n";
                }
                JOptionPane.showMessageDialog(null, lista);
            }
            else if (opcion.equals("2")) {
                String lista = "Puntajes aprobados:\n";
                for (int i = 0; i < cantidad; i++) {
                    if (puntajes[i] >= 60) lista += puntajes[i] + "\n";
                }
                JOptionPane.showMessageDialog(null, lista);
            }
            else if (opcion.equals("3")) {
                String lista = "Puntajes reprobados:\n";
                for (int i = 0; i < cantidad; i++) {
                    if (puntajes[i] < 60) lista += puntajes[i] + "\n";
                }
                JOptionPane.showMessageDialog(null, lista);
            }
            else if (!opcion.equals("4")) {
                JOptionPane.showMessageDialog(null, "Opción inválida.");
            }
        }

        JOptionPane.showMessageDialog(null, "Programa finalizado.");
    }
}
