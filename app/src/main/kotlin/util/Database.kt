package util

import java.sql.Connection
import java.sql.DriverManager

object Database {

    private const val URL =
        "jdbc:mysql://localhost:3307/db_meteran?useSSL=false&serverTimezone=UTC"
    private const val USER = "root"
    private const val PASS = ""

    fun getConnection(): Connection {
        Class.forName("com.mysql.cj.jdbc.Driver")
        return DriverManager.getConnection(URL, USER, PASS)
    }
}