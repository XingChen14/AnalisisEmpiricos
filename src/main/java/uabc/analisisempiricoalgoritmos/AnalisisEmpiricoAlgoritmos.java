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
        // Crear series de datos para la gráfica general
        XYSeries iterativa = new XYSeries("Iterativa");   
        XYSeries gauss = new XYSeries("Gauss");
        XYSeries recursiva = new XYSeries("Recursiva");   

        // Crear series para gráficas individuales
        XYSeries soloIterativa = new XYSeries("Iterativa");
        XYSeries soloGauss = new XYSeries("Gauss");
        XYSeries soloRecursiva = new XYSeries("Recursiva");

        // Probar desde 0 hasta 10
        for (int n = 100; n <= 100000000; n++) {
            long resultadoIterativa = sumatoriaIterativa(n);
            long resultadoGauss = sumatoriaGauss(n);
            long resultadoRecursiva = sumatoriaRecursiva(n);

            // Agregar a la gráfica general
            iterativa.add(n, resultadoIterativa);      
            gauss.add(n, resultadoGauss);
            recursiva.add(n, resultadoRecursiva);      

            // Agregar a gráficas individuales
            soloIterativa.add(n, resultadoIterativa);
            soloGauss.add(n, resultadoGauss);
            soloRecursiva.add(n, resultadoRecursiva);
            
            /*
            System.out.println("n=" + n +
                " Iterativa=" + resultadoIterativa +   
                " Gauss=" + resultadoGauss +
                " Recursiva=" + resultadoRecursiva); 
                */  
        }
        
        // Gráfica Sumatoria Iterativa
        XYSeriesCollection datasetIterativa = new XYSeriesCollection();
        datasetIterativa.addSeries(soloIterativa);

        JFreeChart chartIterativa = ChartFactory.createXYLineChart(
            "Sumatoria Iterativa",
            "Valor de n", 
            "Resultado",
            datasetIterativa, 
            PlotOrientation.VERTICAL,
            true, false, false
        );

        // Gráfica Sumatoria Gauss
        XYSeriesCollection datasetGauss = new XYSeriesCollection();
        datasetGauss.addSeries(soloGauss);

        JFreeChart chartGauss = ChartFactory.createXYLineChart(
            "Sumatoria Gauss",
            "Valor de n", 
            "Resultado",
            datasetGauss, 
            PlotOrientation.VERTICAL,
            true, false, false
        );

        // Gráfica Sumatoria Recursiva
        XYSeriesCollection datasetRecursiva = new XYSeriesCollection();
        datasetRecursiva.addSeries(soloRecursiva);

        JFreeChart chartRecursiva = ChartFactory.createXYLineChart(
            "Sumatoria Recursiva",
            "Valor de n", 
            "Resultado",
            datasetRecursiva, 
            PlotOrientation.VERTICAL,
            true, false, false
        );

        // ===== MOSTRAR TODAS LAS GRÁFICAS =====
        // Gráfica Iterativa
        ChartFrame frameIterativa = new ChartFrame("Sumatoria Iterativa", chartIterativa);
        frameIterativa.setSize(400, 300);
        frameIterativa.setLocation(50, 50);
        frameIterativa.setVisible(true);

        // Gráfica Gauss
        ChartFrame frameGauss = new ChartFrame("Sumatoria Gauss", chartGauss);
        frameGauss.setSize(400, 300);
        frameGauss.setLocation(500, 50);
        frameGauss.setVisible(true);

        // Gráfica Recursiva
        ChartFrame frameRecursiva = new ChartFrame("Sumatoria Recursiva", chartRecursiva);
        frameRecursiva.setSize(400, 300);
        frameRecursiva.setLocation(950, 50);
        frameRecursiva.setVisible(true);
    }
}