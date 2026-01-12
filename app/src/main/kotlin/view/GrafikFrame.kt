package view

import model.Meteran
import org.knowm.xchart.CategoryChartBuilder
import org.knowm.xchart.SwingWrapper
import java.awt.*
import javax.swing.*

class GrafikFrame(private val data: List<Meteran>) : JFrame("Grafik Pemakaian per Jenis") {
    init {
        defaultCloseOperation = DISPOSE_ON_CLOSE
        setSize(800, 600)
        setLocationRelativeTo(null)

        // Hitung total pemakaian per jenis
        val jenisMap = data.groupBy { it.jenis }
            .mapValues { entry -> entry.value.sumOf { it.selisih } }

        val chart = CategoryChartBuilder().width(800).height(600)
            .title("Total Pemakaian per Jenis")
            .xAxisTitle("Jenis")
            .yAxisTitle("Pemakaian")
            .build()

        chart.addSeries("Pemakaian", jenisMap.keys.toList(), jenisMap.values.toList())

        val wrapper = SwingWrapper(chart)
        wrapper.displayChart()
    }
}