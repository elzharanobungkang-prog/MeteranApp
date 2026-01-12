package app

import view.MainFrame
import javax.swing.SwingUtilities

fun main() {
    SwingUtilities.invokeLater {
        MainFrame()
    }
}