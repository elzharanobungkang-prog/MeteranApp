package view

import model.Meteran
import org.knowm.xchart.CategoryChartBuilder
import org.knowm.xchart.XChartPanel
import org.knowm.xchart.style.Styler
import javax.swing.*

class GrafikTabFrame(data: List<Meteran>) : JFrame("Grafik Meteran") {

    private val tabbedPane = JTabbedPane()

    init {
        defaultCloseOperation = DISPOSE_ON_CLOSE
        setSize(800, 500)
        setLocationRelativeTo(null)

        buildCharts(data)

        add(tabbedPane)
    }

    private fun buildCharts(data: List<Meteran>) {

        // Grafik per jenis
        val chartJenis = CategoryChartBuilder().width(700).height(500)
            .title("Pemakaian per Jenis")
            .xAxisTitle("Bulan").yAxisTitle("Selisih").build()
        chartJenis.styler.legendPosition = Styler.LegendPosition.InsideNE

        val bulanList = data.map { it.bulan }
        val listrik = data.filter { it.jenis == "Listrik" }.map { it.selisih }
        val air = data.filter { it.jenis == "Air" }.map { it.selisih }

        if (listrik.isNotEmpty()) chartJenis.addSeries("Listrik", bulanList, listrik)
        if (air.isNotEmpty()) chartJenis.addSeries("Air", bulanList, air)

        val panelJenis = XChartPanel(chartJenis)
        tabbedPane.addTab("Jenis", panelJenis)

        // Grafik biaya
        val chartBiaya = CategoryChartBuilder().width(700).height(500)
            .title("Estimasi Biaya")
            .xAxisTitle("Bulan").yAxisTitle("Biaya").build()
        chartBiaya.styler.legendPosition = Styler.LegendPosition.InsideNE

        val biayaList = data.map { it.biaya }
        if (biayaList.isNotEmpty()) chartBiaya.addSeries("Biaya", bulanList, biayaList)

        val panelBiaya = XChartPanel(chartBiaya)
        tabbedPane.addTab("Biaya", panelBiaya)
    }
}