package view

import model.Meteran
import java.awt.*
import javax.swing.*
import org.knowm.xchart.*

class GrafikMenuFrame(private val data: List<Meteran>) : JFrame("Grafik Meteran") {
    init {
        defaultCloseOperation = DISPOSE_ON_CLOSE
        setSize(800, 600)
        setLocationRelativeTo(null)
        layout = GridLayout(1, 2)

        val btnJenis = JButton("Grafik Pemakaian per Jenis")
        val btnBiaya = JButton("Grafik Biaya per Jenis")

        btnJenis.addActionListener { GrafikFrame(data).isVisible = true }
        btnBiaya.addActionListener { GrafikBiayaFrame(data).isVisible = true }

        add(btnJenis)
        add(btnBiaya)
    }
}