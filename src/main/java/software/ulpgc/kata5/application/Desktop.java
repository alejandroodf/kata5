package software.ulpgc.kata5.application;

import org.jfree.chart.ChartFactory;
import org.jfree.chart.ChartPanel;
import org.jfree.chart.JFreeChart;
import org.jfree.data.xy.XYSeries;
import org.jfree.data.xy.XYSeriesCollection;
import software.ulpgc.kata5.architecture.io.Store;
import software.ulpgc.kata5.architecture.io.viewmodel.Histogram;

import javax.swing.*;
import java.awt.*;
import java.util.stream.Stream;
import software.ulpgc.kata5.architecture.io.model.Movie;
public class Desktop extends JFrame {
    private  final Store store;

    private Desktop(Store store) throws HeadlessException{
        this.store = store;
        this.setTitle("Histograma");
        this.setResizable(false);
        this.setSize(800, 600);
        this.setLocationRelativeTo(null);
    }

    public static Desktop create(){
        return new Desktop();
    }

    public Desktop display(Histogram histogram){
        this.getContentPane().add(chartPanelWith(histogram));
        return this;
    }

    private ChartPanel chartPanelWith(Histogram histogram) {
        return new ChartPanel(chartWith(histogram));
    }

    private JFreeChart chartWith(Histogram histogram){
        return ChartFactory.createHistogram(
                histogram.title(),
                histogram.x(),
                histogram.y(),
                datasetWith(histogram)
        );
    }

    private XYSeriesCollection datasetWith(Histogram histogram) {
        XYSeriesCollection dataset = new XYSeriesCollection();
        dataset.addSeries(seriesIN(histogram));
        return dataset;
    }

    private XYSeries seriesIN(Histogram histogram) {
        XYSeries series = new XYSeries(histogram.legend());
        for (int bin : histogram){
            series.add(bin, histogram.count(bin));
        }
        return series;
    }

    private static Stream<Movie> movies(Store store){
        return store.movies();
    }
}
