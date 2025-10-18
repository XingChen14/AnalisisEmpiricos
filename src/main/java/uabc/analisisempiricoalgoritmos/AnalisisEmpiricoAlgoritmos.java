package uabc.analisisempiricoalgoritmos;

import org.jfree.chart.ChartFactory;
import org.jfree.chart.ChartFrame;
import org.jfree.chart.JFreeChart;
import org.jfree.chart.plot.PlotOrientation;
import org.jfree.data.xy.XYSeries;
import org.jfree.data.xy.XYSeriesCollection;

public class AnalisisEmpiricoAlgoritmos {

    // 1. Sumatoria Iterativa
    public static long sumatoriaIterativa(int n) {        
        long suma = 0;
        for (int i = 0; i <= n; i++) {
            suma += i;
        }
        return suma;
    }

    // 2. Sumatoria de Gauss
    public static long sumatoriaGauss(int n) {
        return (long) n * (n + 1) / 2;
    }

    // 3. Sumatoria Recursiva
    public static long sumatoriaRecursiva(int n) {        
        if (n == 0) {
            return 0;
        }
        return n + sumatoriaRecursiva(n - 1);
    }

    public static void main(String[] args) {
        // Crear series de datos para el tiempo de ejecución
        XYSeries tiempoIterativa = new XYSeries("Iterativa");   
        XYSeries tiempoGauss = new XYSeries("Gauss");
        XYSeries tiempoRecursiva = new XYSeries("Recursiva");   

        // Probar con diferentes valores de n - desde 100 hasta 100,000,000
        // Para la recursiva usamos valores más pequeños para evitar StackOverflow
        int[] valoresN = {100, 500, 1000, 5000, 10000, 50000, 100000, 500000, 1000000, 
                          5000000, 10000000, 50000000, 100000000};
        
        System.out.println("=== ANÁLISIS EMPÍRICO DE ALGORITMOS DE SUMATORIA ===");
        System.out.println("n | Iterativa (μs) | Gauss (μs) | Recursiva (μs)");
        System.out.println("---------------------------------------------------");
        
        for (int n : valoresN) {
            System.out.print("n=" + n + " | ");

            // Medir tiempo para sumatoria iterativa
            long inicio = System.nanoTime();
            long resultadoIterativa = sumatoriaIterativa(n);
            long fin = System.nanoTime();
            long tiempoNanoIterativa = fin - inicio;
            double tiempoMicroIterativa = tiempoNanoIterativa / 1000.0;
            tiempoIterativa.add(n, tiempoMicroIterativa);
            System.out.print("Iter: " + String.format("%.2f", tiempoMicroIterativa) + " μs | ");

            // Medir tiempo para sumatoria Gauss
            inicio = System.nanoTime();
            long resultadoGauss = sumatoriaGauss(n);
            fin = System.nanoTime();
            long tiempoNanoGauss = fin - inicio;
            double tiempoMicroGauss = tiempoNanoGauss / 1000.0;
            tiempoGauss.add(n, tiempoMicroGauss);
            System.out.print("Gauss: " + String.format("%.2f", tiempoMicroGauss) + " μs | ");

            // Variables para la recursiva
            double tiempoMicroRecursiva = 0;
            long resultadoRecursiva = 0;
            boolean recursivaEjecutada = false;

            // Medir tiempo para sumatoria recursiva (solo para n pequeños)
            if (n <= 10000) { // Limitar para evitar StackOverflow
                try {
                    inicio = System.nanoTime();
                    resultadoRecursiva = sumatoriaRecursiva(n);
                    fin = System.nanoTime();
                    long tiempoNanoRecursiva = fin - inicio;
                    tiempoMicroRecursiva = tiempoNanoRecursiva / 1000.0;
                    tiempoRecursiva.add(n, tiempoMicroRecursiva);
                    recursivaEjecutada = true;
                    System.out.print("Rec: " + String.format("%.2f", tiempoMicroRecursiva) + " μs");
                } catch (StackOverflowError e) {
                    System.out.print("Rec: StackOverflow");
                }
            } else {
                System.out.print("Rec: No medido");
            }
            
            System.out.println();
            
            // Verificar que todos los algoritmos den el mismo resultado (para n pequeños)
            if (n <= 10000 && recursivaEjecutada) {
                if (resultadoIterativa != resultadoGauss || resultadoIterativa != resultadoRecursiva) {
                    System.err.println("ERROR: Los resultados no coinciden para n=" + n);
                }
            }
        }
        
        // Crear gráficas individuales para cada algoritmo
        crearGraficaIndividual(tiempoIterativa, "Sumatoria Iterativa", "iterativa");
        crearGraficaIndividual(tiempoGauss, "Sumatoria de Gauss", "gauss");
        crearGraficaIndividual(tiempoRecursiva, "Sumatoria Recursiva", "recursiva");
    }
    
    private static void crearGraficaIndividual(XYSeries serie, String titulo, String tipo) {
        XYSeriesCollection dataset = new XYSeriesCollection();
        dataset.addSeries(serie);

        JFreeChart chart = ChartFactory.createXYLineChart(
            "Tiempo de Ejecución - " + titulo,
            "Valor de n", 
            "Tiempo (microsegundos)",
            dataset, 
            PlotOrientation.VERTICAL,
            true, true, false
        );

        ChartFrame frame = new ChartFrame(titulo, chart);
        frame.setSize(500, 300);
        frame.setVisible(true);
    }
}