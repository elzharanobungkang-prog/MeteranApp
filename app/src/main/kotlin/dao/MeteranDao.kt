package dao

import model.Meteran
import util.Database

class MeteranDao {

    fun insert(m: Meteran) {
        val sql = """
            INSERT INTO meteran_baru 
            (jenis, bulan, angka_awal, angka_akhir, selisih, biaya)
            VALUES (?, ?, ?, ?, ?, ?)
        """
        Database.getConnection().use { c ->
            c.prepareStatement(sql).use {
                it.setString(1, m.jenis)
                it.setString(2, m.bulan)
                it.setInt(3, m.angkaAwal)
                it.setInt(4, m.angkaAkhir)
                it.setInt(5, m.selisih)
                it.setDouble(6, m.biaya)
                it.executeUpdate()
            }
        }
    }

    fun update(m: Meteran) {
        val sql = """
            UPDATE meteran_baru SET
            jenis=?, bulan=?, angka_awal=?, angka_akhir=?, selisih=?, biaya=?
            WHERE id=?
        """
        Database.getConnection().use { c ->
            c.prepareStatement(sql).use {
                it.setString(1, m.jenis)
                it.setString(2, m.bulan)
                it.setInt(3, m.angkaAwal)
                it.setInt(4, m.angkaAkhir)
                it.setInt(5, m.selisih)
                it.setDouble(6, m.biaya)
                it.setInt(7, m.id)
                it.executeUpdate()
            }
        }
    }

    fun delete(id: Int) {
        Database.getConnection().use {
            it.prepareStatement("DELETE FROM meteran_baru WHERE id=?").apply {
                setInt(1, id)
                executeUpdate()
            }
        }
    }

    fun getAll(): List<Meteran> {
        val list = mutableListOf<Meteran>()
        Database.getConnection().use { conn ->
            val rs = conn.createStatement()
                .executeQuery("SELECT * FROM meteran_baru ORDER BY id DESC")

            while (rs.next()) {
                list.add(
                    Meteran(
                        id = rs.getInt("id"),
                        jenis = rs.getString("jenis") ?: "",
                        bulan = rs.getString("bulan") ?: "",
                        angkaAwal = rs.getInt("angka_awal"),
                        angkaAkhir = rs.getInt("angka_akhir"),
                        selisih = rs.getInt("selisih"),
                        biaya = rs.getDouble("biaya")
                    )
                )
            }
        }
        return list
    }
}