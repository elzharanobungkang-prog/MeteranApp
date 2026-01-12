package view

import dao.MeteranDao
import model.Meteran
import org.knowm.xchart.CategoryChartBuilder
import org.knowm.xchart.XChartPanel
import org.knowm.xchart.style.Styler
import java.awt.*
import javax.swing.*
import javax.swing.event.DocumentEvent
import javax.swing.event.DocumentListener
import javax.swing.table.DefaultTableModel

class MainFrame : JFrame("Aplikasi Pencatatan Meteran") {

    private val dao = MeteranDao()
    private var selectedId: Int? = null

    // ====== FORM ======
    private val tfBulan = JTextField()
    private val tfAwal = JTextField()
    private val tfAkhir = JTextField()
    private val tfSelisih = JTextField()
    private val tfTarif = JTextField()
    private val tfBiaya = JTextField()
    private val cbJenis = JComboBox(arrayOf("Listrik", "Air"))

    // ====== TABLE ======
    private val tableModel = DefaultTableModel(
        arrayOf("ID", "Jenis", "Bulan", "Awal", "Akhir", "Selisih", "Biaya"), 0
    )
    private val table = JTable(tableModel)

    private val tarif = mapOf(
        "Listrik" to 1500.0,
        "Air" to 750.0
    )

    // ====== TAB PANEL UNTUK GRAFIK ======
    private val tabPanel = JTabbedPane()

    init {
        defaultCloseOperation = EXIT_ON_CLOSE
        setSize(1050, 650)
        setLocationRelativeTo(null)
        layout = BorderLayout(10, 10)
        background = Color(220, 235, 250) // soft light blue

        // Panel kanan: tabel + chart
        val rightPanel = JPanel(BorderLayout())
        rightPanel.background = Color(220, 235, 250)
        table.background = Color(255, 255, 255)
        table.fillsViewportHeight = true
        table.foreground = Color(0, 0, 0)
        table.font = Font("SansSerif", Font.PLAIN, 13)
        table.rowHeight = 22
        table.tableHeader.background = Color(180, 210, 250)
        table.tableHeader.font = Font("SansSerif", Font.BOLD, 13)

        rightPanel.add(JScrollPane(table), BorderLayout.CENTER)
        rightPanel.add(tabPanel, BorderLayout.SOUTH)

        val split = JSplitPane(JSplitPane.HORIZONTAL_SPLIT, buildForm(), rightPanel)
        split.resizeWeight = 0.3
        add(split, BorderLayout.CENTER)

        tfSelisih.isEditable = false
        tfBiaya.isEditable = false
        tfTarif.text = tarif["Listrik"].toString()

        cbJenis.addActionListener {
            tfTarif.text = tarif[cbJenis.selectedItem.toString()].toString()
            hitung()
        }

        tfAwal.document.addDocumentListener(listener())
        tfAkhir.document.addDocumentListener(listener())
        tfTarif.document.addDocumentListener(listener())

        table.selectionModel.addListSelectionListener {
            if (!it.valueIsAdjusting && table.selectedRow >= 0) {
                val r = table.selectedRow
                selectedId = tableModel.getValueAt(r, 0).toString().toInt()
                cbJenis.selectedItem = tableModel.getValueAt(r, 1).toString()
                tfBulan.text = tableModel.getValueAt(r, 2).toString()
                tfAwal.text = tableModel.getValueAt(r, 3).toString()
                tfAkhir.text = tableModel.getValueAt(r, 4).toString()
                tfSelisih.text = tableModel.getValueAt(r, 5).toString()
                tfBiaya.text = tableModel.getValueAt(r, 6).toString()
            }
        }

        loadTable()
        updateCharts()
        isVisible = true
    }

    private fun buildForm(): JPanel {
        val panel = JPanel()
        panel.layout = BoxLayout(panel, BoxLayout.Y_AXIS)
        panel.background = Color(200, 220, 245)
        panel.border = BorderFactory.createEmptyBorder(15, 15, 15, 15)

        fun addField(label: String, field: JComponent) {
            val p = JPanel(BorderLayout(5, 5))
            p.background = Color(200, 220, 245)
            val lbl = JLabel(label)
            lbl.font = Font("SansSerif", Font.PLAIN, 13)
            lbl.preferredSize = Dimension(80, 25)
            field.font = Font("SansSerif", Font.PLAIN, 13)
            field.preferredSize = Dimension(180, 25)
            field.background = Color(255, 255, 255)
            p.add(lbl, BorderLayout.WEST)
            p.add(field, BorderLayout.CENTER)
            panel.add(p)
            panel.add(Box.createVerticalStrut(6))
        }

        addField("Jenis", cbJenis)
        addField("Bulan", tfBulan)
        addField("Awal", tfAwal)
        addField("Akhir", tfAkhir)
        addField("Selisih", tfSelisih)
        addField("Tarif", tfTarif)
        addField("Biaya", tfBiaya)

        val btnPanel = JPanel(GridLayout(2, 2, 8, 8))
        btnPanel.background = Color(200, 220, 245)
        val btnSimpan = JButton("Simpan")
        val btnUpdate = JButton("Update")
        val btnHapus = JButton("Hapus")
        val btnGrafik = JButton("Tampilkan Grafik")

        // Tombol biru
        val btns = listOf(btnSimpan, btnUpdate, btnHapus, btnGrafik)
        btns.forEach {
            it.font = Font("SansSerif", Font.PLAIN, 13)
            it.preferredSize = Dimension(110, 30)
            it.background = Color(100, 150, 230)
            it.foreground = Color(255, 255, 255)
            it.isFocusPainted = false
        }

        btnSimpan.addActionListener { simpan() }
        btnUpdate.addActionListener { update() }
        btnHapus.addActionListener { hapus() }
        btnGrafik.addActionListener { updateCharts() }

        btnPanel.add(btnSimpan)
        btnPanel.add(btnUpdate)
        btnPanel.add(btnHapus)
        btnPanel.add(btnGrafik)

        panel.add(btnPanel)
        panel.add(Box.createVerticalGlue())
        return panel
    }

    private fun hitung() {
        val awal = tfAwal.text.toIntOrNull() ?: return
        val akhir = tfAkhir.text.toIntOrNull() ?: return
        val tarif = tfTarif.text.toDoubleOrNull() ?: return
        val selisih = akhir - awal
        tfSelisih.text = selisih.toString()
        tfBiaya.text = (selisih * tarif).toString()
    }

    private fun simpan() {
        dao.insert(
            Meteran(
                id = 0,
                bulan = tfBulan.text,
                angkaAwal = tfAwal.text.toInt(),
                angkaAkhir = tfAkhir.text.toInt(),
                selisih = tfSelisih.text.toInt(),
                biaya = tfBiaya.text.toDouble(),
                jenis = cbJenis.selectedItem.toString()
            )
        )
        loadTable()
        clear()
        updateCharts()
    }

    private fun update() {
        if (selectedId == null) return
        dao.update(
            Meteran(
                id = selectedId!!,
                bulan = tfBulan.text,
                angkaAwal = tfAwal.text.toInt(),
                angkaAkhir = tfAkhir.text.toInt(),
                selisih = tfSelisih.text.toInt(),
                biaya = tfBiaya.text.toDouble(),
                jenis = cbJenis.selectedItem.toString()
            )
        )
        loadTable()
        clear()
        updateCharts()
    }

    private fun hapus() {
        if (selectedId == null) return
        dao.delete(selectedId!!)
        loadTable()
        clear()
        updateCharts()
    }

    private fun loadTable() {
        tableModel.rowCount = 0
        dao.getAll().forEach {
            tableModel.addRow(arrayOf(it.id, it.jenis, it.bulan, it.angkaAwal, it.angkaAkhir, it.selisih, it.biaya))
        }
    }

    private fun clear() {
        selectedId = null
        tfBulan.text = ""
        tfAwal.text = ""
        tfAkhir.text = ""
        tfSelisih.text = ""
        tfBiaya.text = ""
    }

    private fun listener(): DocumentListener = object : DocumentListener {
        override fun insertUpdate(e: DocumentEvent?) = hitung()
        override fun removeUpdate(e: DocumentEvent?) = hitung()
        override fun changedUpdate(e: DocumentEvent?) = hitung()
    }

    private fun updateCharts() {
        tabPanel.removeAll()
        val data = dao.getAll()

        // ===== GRAFIK PER JENIS =====
        val chartJenis = CategoryChartBuilder()
            .width(600)
            .height(280)
            .title("Pemakaian per Jenis")
            .xAxisTitle("Bulan")
            .yAxisTitle("Selisih")
            .build()
        chartJenis.styler.legendPosition = Styler.LegendPosition.InsideNE
        chartJenis.styler.availableSpaceFill = 0.8
        chartJenis.styler.isOverlapped = false
        chartJenis.styler.plotGridLinesColor = Color(210, 225, 245)

        val listrikBulan = data.filter { it.jenis == "Listrik" }.map { it.bulan }
        val listrikSelisih = data.filter { it.jenis == "Listrik" }.map { it.selisih }
        if (listrikBulan.isNotEmpty()) chartJenis.addSeries("Listrik", listrikBulan, listrikSelisih).fillColor = Color(60, 120, 220)

        val airBulan = data.filter { it.jenis == "Air" }.map { it.bulan }
        val airSelisih = data.filter { it.jenis == "Air" }.map { it.selisih }
        if (airBulan.isNotEmpty()) chartJenis.addSeries("Air", airBulan, airSelisih).fillColor = Color(100, 180, 255)

        tabPanel.addTab("Pemakaian per Jenis", XChartPanel(chartJenis))

        // ===== GRAFIK BIAYA =====
        val chartBiaya = CategoryChartBuilder()
            .width(600)
            .height(280)
            .title("Estimasi Biaya")
            .xAxisTitle("Bulan")
            .yAxisTitle("Biaya")
            .build()
        chartBiaya.styler.legendPosition = Styler.LegendPosition.InsideNE
        chartBiaya.styler.availableSpaceFill = 0.8
        chartBiaya.styler.isOverlapped = false
        chartBiaya.styler.plotGridLinesColor = Color(210, 225, 245)

        val bulan = data.map { it.bulan }
        val biaya = data.map { it.biaya }
        if (bulan.isNotEmpty()) chartBiaya.addSeries("Biaya", bulan, biaya).fillColor = Color(70, 130, 250)

        tabPanel.addTab("Estimasi Biaya", XChartPanel(chartBiaya))
    }
}