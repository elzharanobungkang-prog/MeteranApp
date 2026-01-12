package view

import model.Meteran
import org.knowm.xchart.CategoryChartBuilder
import org.knowm.xchart.SwingWrapper
import javax.swing.*

class GrafikBiayaFrame(private val data: List<Meteran>) : JFrame("Grafik Biaya per Jenis") {
    init {
        defaultCloseOperation = DISPOSE_ON_CLOSE
        setSize(800, 600)
        setLocationRelativeTo(null)

        val jenisMap = data.groupBy { it.jenis }
            .mapValues { entry -> entry.value.sumOf { it.biaya } }

        val chart = CategoryChartBuilder().width(800).height(600)
            .title("Total Biaya per Jenis")
            .xAxisTitle("Jenis")
            .yAxisTitle("Biaya")
            .build()

        chart.addSeries("Biaya", jenisMap.keys.toList(), jenisMap.values.toList())

        SwingWrapper(chart).displayChart()
    }
}