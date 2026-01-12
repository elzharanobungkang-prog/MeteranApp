package model

data class Meteran(
    val id: Int,
    val jenis: String,
    val bulan: String,
    val angkaAwal: Int,
    val angkaAkhir: Int,
    val selisih: Int,
    val biaya: Double
)