import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

public class AnalizadorDatosCuantitativos {

    private static final Scanner scanner = new Scanner(System.in);
    private static final List<Double> datos = new ArrayList<>();

    public static void main(String[] args) {
        ejecutarMenu();
        scanner.close();
    }

    private static void ejecutarMenu() {
        int opcion;

        do {
            mostrarMenu();
            opcion = leerEntero("Selecciona una opción: ", 0, 7);
            System.out.println();

            switch (opcion) {
                case 1:
                    registrarDatosNumericos();
                    break;
                case 2:
                    mostrarEstadisticaDescriptiva();
                    break;
                case 3:
                    mostrarPuntuacionesZ();
                    break;
                case 4:
                    mostrarFasesRecoleccionDatos();
                    break;
                case 5:
                    mostrarRequisitosInstrumento();
                    break;
                case 6:
                    mostrarTiposAnalisisCuantitativo();
                    break;
                case 7:
                    exportarResumen();
                    break;
                case 0:
                    System.out.println("Programa finalizado.");
                    break;
                default:
                    System.out.println("Opción no válida.");
                    break;
            }

            if (opcion != 0) {
                pausar();
            }
        } while (opcion != 0);
    }

    private static void mostrarMenu() {
        limpiarPantallaVisual();
        System.out.println("=================================================");
        System.out.println("       ANALIZADOR DE DATOS CUANTITATIVOS");
        System.out.println("=================================================");
        System.out.println("1. Registrar datos numéricos");
        System.out.println("2. Ver estadística descriptiva");
        System.out.println("3. Calcular puntuaciones z");
        System.out.println("4. Consultar fases de recolección de datos");
        System.out.println("5. Consultar requisitos de un instrumento");
        System.out.println("6. Consultar tipos de análisis cuantitativo");
        System.out.println("7. Exportar resumen");
        System.out.println("0. Salir");
        System.out.println("=================================================");
        System.out.println("Datos registrados: " + datos.size());
        System.out.println("=================================================");
    }

    private static void registrarDatosNumericos() {
        mostrarTitulo("Registro de datos numéricos");

        if (!datos.isEmpty()) {
            System.out.println("Actualmente existen " + datos.size() + " datos registrados.");
            String limpiar = leerSiNo("¿Deseas borrar los datos anteriores? (SI/NO): ");

            if (limpiar.equals("SI")) {
                datos.clear();
                System.out.println("Datos anteriores eliminados.");
            }
        }

        System.out.println("\nIngresa valores numéricos uno por uno.");
        System.out.println("Escribe FIN para terminar el registro.");
        System.out.println("También puedes usar decimales con punto o coma.");
        System.out.println();

        while (true) {
            System.out.print("Dato " + (datos.size() + 1) + ": ");
            String entrada = scanner.nextLine().trim();

            if (entrada.equalsIgnoreCase("FIN")) {
                break;
            }

            try {
                double valor = Double.parseDouble(entrada.replace(",", "."));
                datos.add(valor);
            } catch (NumberFormatException error) {
                System.out.println("Entrada no válida. Ingresa un número o escribe FIN.");
            }
        }

        System.out.println("\nRegistro finalizado. Datos capturados: " + datos.size());
    }

    private static void mostrarEstadisticaDescriptiva() {
        mostrarTitulo("Estadística descriptiva");

        if (!hayDatosRegistrados()) {
            return;
        }

        Estadistica estadistica = calcularEstadistica();

        System.out.println("Datos ordenados: " + obtenerDatosOrdenados());
        System.out.println();
        System.out.println("Cantidad de datos: " + estadistica.cantidad);
        System.out.printf("Media: %.4f%n", estadistica.media);
        System.out.printf("Mediana: %.4f%n", estadistica.mediana);
        System.out.println("Moda: " + estadistica.moda);
        System.out.printf("Mínimo: %.4f%n", estadistica.minimo);
        System.out.printf("Máximo: %.4f%n", estadistica.maximo);
        System.out.printf("Rango: %.4f%n", estadistica.rango);
        System.out.printf("Varianza muestral: %.4f%n", estadistica.varianzaMuestral);
        System.out.printf("Desviación estándar muestral: %.4f%n", estadistica.desviacionEstandarMuestral);

        System.out.println();
        mostrarDistribucionFrecuencias();
    }

    private static void mostrarPuntuacionesZ() {
        mostrarTitulo("Puntuaciones z");

        if (!hayDatosRegistrados()) {
            return;
        }

        Estadistica estadistica = calcularEstadistica();

        if (estadistica.desviacionEstandarMuestral == 0) {
            System.out.println("No es posible calcular puntuaciones z porque la desviación estándar es 0.");
            return;
        }

        System.out.println("Fórmula aplicada: z = (x - media) / desviación estándar");
        System.out.println();

        for (double dato : datos) {
            double z = (dato - estadistica.media) / estadistica.desviacionEstandarMuestral;
            System.out.printf("x = %.4f -> z = %.4f%n", dato, z);
        }
    }

    private static void mostrarFasesRecoleccionDatos() {
        mostrarTitulo("Fases de recolección de datos cuantitativos");

        String[] fases = {
                "1. Redefinir propósitos, variables, participantes y contexto.",
                "2. Revisar literatura e instrumentos relacionados con las variables.",
                "3. Identificar el dominio de las variables e indicadores.",
                "4. Tomar decisiones sobre tipo, formato y administración del instrumento.",
                "5. Construir el instrumento de medición.",
                "6. Aplicar una prueba piloto.",
                "7. Elaborar la versión final y el procedimiento de aplicación.",
                "8. Entrenar al personal que administrará, codificará e interpretará.",
                "9. Obtener autorizaciones para aplicar el instrumento.",
                "10. Administrar el instrumento y preparar los datos para análisis."
        };

        for (String fase : fases) {
            System.out.println(fase);
        }
    }

    private static void mostrarRequisitosInstrumento() {
        mostrarTitulo("Requisitos de un instrumento de medición");

        System.out.println("1. Confiabilidad");
        System.out.println("   Grado en que un instrumento produce resultados consistentes y coherentes.");
        System.out.println();

        System.out.println("2. Validez");
        System.out.println("   Grado en que un instrumento mide la variable que pretende medir.");
        System.out.println("   Puede revisarse mediante evidencia de contenido, criterio y constructo.");
        System.out.println();

        System.out.println("3. Objetividad");
        System.out.println("   Grado en que la aplicación, calificación e interpretación reducen sesgos.");
    }

    private static void mostrarTiposAnalisisCuantitativo() {
        mostrarTitulo("Tipos de análisis cuantitativo");

        System.out.println("1. Estadística descriptiva");
        System.out.println("   Resume los datos mediante media, mediana, moda, rango, varianza, desviación estándar y frecuencias.");
        System.out.println();

        System.out.println("2. Estadística inferencial");
        System.out.println("   Permite estimar parámetros y probar hipótesis a partir de una muestra.");
        System.out.println();

        System.out.println("3. Análisis paramétrico");
        System.out.println("   Incluye técnicas como correlación, regresión lineal, prueba t y análisis de varianza.");
        System.out.println();

        System.out.println("4. Análisis no paramétrico");
        System.out.println("   Incluye pruebas como chi cuadrada y coeficientes de Spearman o Kendall.");
        System.out.println();

        System.out.println("5. Análisis multivariado");
        System.out.println("   Trabaja con varias variables para estudiar relaciones más complejas.");
    }

    private static void exportarResumen() {
        mostrarTitulo("Exportar resumen");

        String archivo = "resumen_analisis_cuantitativo.txt";

        try (
                PrintWriter writer = new PrintWriter(
                        new OutputStreamWriter(
                                new FileOutputStream(archivo),
                                StandardCharsets.UTF_8
                        )
                )
        ) {
            writer.print(generarResumen());
            System.out.println("Resumen exportado correctamente en: " + archivo);
        } catch (IOException error) {
            System.out.println("No fue posible exportar el resumen.");
        }
    }

    private static String generarResumen() {
        StringBuilder resumen = new StringBuilder();

        resumen.append("ANALIZADOR DE DATOS CUANTITATIVOS\n");
        resumen.append("========================================\n\n");

        resumen.append("DATOS REGISTRADOS\n");
        resumen.append("----------------------------------------\n");

        if (datos.isEmpty()) {
            resumen.append("Sin datos registrados.\n\n");
        } else {
            resumen.append(obtenerDatosOrdenados()).append("\n\n");

            Estadistica estadistica = calcularEstadistica();

            resumen.append("ESTADÍSTICA DESCRIPTIVA\n");
            resumen.append("----------------------------------------\n");
            resumen.append("Cantidad de datos: ").append(estadistica.cantidad).append("\n");
            resumen.append(String.format("Media: %.4f%n", estadistica.media));
            resumen.append(String.format("Mediana: %.4f%n", estadistica.mediana));
            resumen.append("Moda: ").append(estadistica.moda).append("\n");
            resumen.append(String.format("Mínimo: %.4f%n", estadistica.minimo));
            resumen.append(String.format("Máximo: %.4f%n", estadistica.maximo));
            resumen.append(String.format("Rango: %.4f%n", estadistica.rango));
            resumen.append(String.format("Varianza muestral: %.4f%n", estadistica.varianzaMuestral));
            resumen.append(String.format("Desviación estándar muestral: %.4f%n", estadistica.desviacionEstandarMuestral));
            resumen.append("\n");

            if (estadistica.desviacionEstandarMuestral != 0) {
                resumen.append("PUNTUACIONES Z\n");
                resumen.append("----------------------------------------\n");

                for (double dato : datos) {
                    double z = (dato - estadistica.media) / estadistica.desviacionEstandarMuestral;
                    resumen.append(String.format("x = %.4f -> z = %.4f%n", dato, z));
                }

                resumen.append("\n");
            }
        }

        resumen.append("CONCEPTOS DEL PROYECTO\n");
        resumen.append("----------------------------------------\n");
        resumen.append("- Recolección de datos cuantitativos.\n");
        resumen.append("- Instrumentos de medición.\n");
        resumen.append("- Confiabilidad, validez y objetividad.\n");
        resumen.append("- Estadística descriptiva.\n");
        resumen.append("- Puntuaciones z.\n");
        resumen.append("- Preparación de datos para análisis.\n");

        return resumen.toString();
    }

    private static Estadistica calcularEstadistica() {
        List<Double> ordenados = obtenerDatosOrdenados();
        int cantidad = ordenados.size();

        double suma = 0;

        for (double dato : ordenados) {
            suma += dato;
        }

        double media = suma / cantidad;
        double mediana = calcularMediana(ordenados);
        String moda = calcularModa(ordenados);
        double minimo = ordenados.get(0);
        double maximo = ordenados.get(cantidad - 1);
        double rango = maximo - minimo;
        double varianzaMuestral = calcularVarianzaMuestral(ordenados, media);
        double desviacionEstandarMuestral = Math.sqrt(varianzaMuestral);

        return new Estadistica(
                cantidad,
                media,
                mediana,
                moda,
                minimo,
                maximo,
                rango,
                varianzaMuestral,
                desviacionEstandarMuestral
        );
    }

    private static double calcularMediana(List<Double> ordenados) {
        int cantidad = ordenados.size();

        if (cantidad % 2 == 1) {
            return ordenados.get(cantidad / 2);
        }

        double valorCentral1 = ordenados.get((cantidad / 2) - 1);
        double valorCentral2 = ordenados.get(cantidad / 2);

        return (valorCentral1 + valorCentral2) / 2;
    }

    private static String calcularModa(List<Double> ordenados) {
        Map<Double, Integer> frecuencias = new LinkedHashMap<>();

        for (double dato : ordenados) {
            frecuencias.put(dato, frecuencias.getOrDefault(dato, 0) + 1);
        }

        int frecuenciaMayor = 0;

        for (int frecuencia : frecuencias.values()) {
            if (frecuencia > frecuenciaMayor) {
                frecuenciaMayor = frecuencia;
            }
        }

        if (frecuenciaMayor == 1) {
            return "Sin moda";
        }

        List<Double> modas = new ArrayList<>();

        for (Map.Entry<Double, Integer> entrada : frecuencias.entrySet()) {
            if (entrada.getValue() == frecuenciaMayor) {
                modas.add(entrada.getKey());
            }
        }

        return modas + " (frecuencia: " + frecuenciaMayor + ")";
    }

    private static double calcularVarianzaMuestral(List<Double> ordenados, double media) {
        if (ordenados.size() < 2) {
            return 0;
        }

        double sumaDiferencias = 0;

        for (double dato : ordenados) {
            sumaDiferencias += Math.pow(dato - media, 2);
        }

        return sumaDiferencias / (ordenados.size() - 1);
    }

    private static void mostrarDistribucionFrecuencias() {
        System.out.println("Distribución de frecuencias");

        List<Double> ordenados = obtenerDatosOrdenados();

        Map<Double, Integer> frecuencias = new LinkedHashMap<>();

        for (double dato : ordenados) {
            frecuencias.put(dato, frecuencias.getOrDefault(dato, 0) + 1);
        }

        if (frecuencias.size() <= 10) {
            for (Map.Entry<Double, Integer> entrada : frecuencias.entrySet()) {
                System.out.printf("%.4f -> %d%n", entrada.getKey(), entrada.getValue());
            }

            return;
        }

        mostrarFrecuenciasPorIntervalos(ordenados, 5);
    }

    private static void mostrarFrecuenciasPorIntervalos(List<Double> ordenados, int numeroIntervalos) {
        double minimo = ordenados.get(0);
        double maximo = ordenados.get(ordenados.size() - 1);
        double amplitud = (maximo - minimo) / numeroIntervalos;

        if (amplitud == 0) {
            System.out.printf("%.4f -> %d%n", minimo, ordenados.size());
            return;
        }

        int[] frecuencias = new int[numeroIntervalos];

        for (double dato : ordenados) {
            int indice = (int) ((dato - minimo) / amplitud);

            if (indice == numeroIntervalos) {
                indice--;
            }

            frecuencias[indice]++;
        }

        for (int i = 0; i < numeroIntervalos; i++) {
            double inicio = minimo + (i * amplitud);
            double fin = inicio + amplitud;

            if (i == numeroIntervalos - 1) {
                System.out.printf("[%.4f - %.4f] -> %d%n", inicio, fin, frecuencias[i]);
            } else {
                System.out.printf("[%.4f - %.4f) -> %d%n", inicio, fin, frecuencias[i]);
            }
        }
    }

    private static boolean hayDatosRegistrados() {
        if (datos.isEmpty()) {
            System.out.println("Primero registra datos numéricos desde la opción 1.");
            return false;
        }

        return true;
    }

    private static List<Double> obtenerDatosOrdenados() {
        List<Double> ordenados = new ArrayList<>(datos);
        Collections.sort(ordenados);
        return ordenados;
    }

    private static String leerSiNo(String mensaje) {
        while (true) {
            System.out.print(mensaje);
            String entrada = scanner.nextLine().trim().toUpperCase();

            if (entrada.equals("SI") || entrada.equals("NO")) {
                return entrada;
            }

            System.out.println("Respuesta no válida. Escribe SI o NO.");
        }
    }

    private static int leerEntero(String mensaje, int minimo, int maximo) {
        while (true) {
            System.out.print(mensaje);
            String entrada = scanner.nextLine().trim();

            try {
                int numero = Integer.parseInt(entrada);

                if (numero >= minimo && numero <= maximo) {
                    return numero;
                }

                System.out.printf("Ingresa un número entre %d y %d.%n", minimo, maximo);
            } catch (NumberFormatException error) {
                System.out.println("Entrada no válida. Ingresa un número entero.");
            }
        }
    }

    private static void mostrarTitulo(String titulo) {
        System.out.println("-------------------------------------------------");
        System.out.println(titulo.toUpperCase());
        System.out.println("-------------------------------------------------");
    }

    private static void pausar() {
        System.out.println("\nPresiona Enter para volver al menú principal...");
        scanner.nextLine();
    }

    private static void limpiarPantallaVisual() {
        System.out.println("\n\n");
    }

    private static class Estadistica {
        int cantidad;
        double media;
        double mediana;
        String moda;
        double minimo;
        double maximo;
        double rango;
        double varianzaMuestral;
        double desviacionEstandarMuestral;

        Estadistica(
                int cantidad,
                double media,
                double mediana,
                String moda,
                double minimo,
                double maximo,
                double rango,
                double varianzaMuestral,
                double desviacionEstandarMuestral
        ) {
            this.cantidad = cantidad;
            this.media = media;
            this.mediana = mediana;
            this.moda = moda;
            this.minimo = minimo;
            this.maximo = maximo;
            this.rango = rango;
            this.varianzaMuestral = varianzaMuestral;
            this.desviacionEstandarMuestral = desviacionEstandarMuestral;
        }
    }
}
