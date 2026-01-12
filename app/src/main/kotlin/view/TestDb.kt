fun main() {
    try {
        val conn = util.Database.getConnection()
        println("✔ Koneksi ke database berhasil!")
        conn.close()
    } catch (ex: Exception) {
        println("❌ Gagal koneksi ke database!")
        ex.printStackTrace()
    }
}