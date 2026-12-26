package com.vortex.optimizer.mobile

import android.content.pm.PackageManager
import rikka.shizuku.Shizuku

/**
 * Executa comandos de shell com o privilégio que o Shizuku empresta ao app
 * (equivalente a "adb shell"), sem precisar de root nem de PC depois do
 * pareamento inicial do Shizuku.
 *
 * `Shizuku.newProcess` não é mais exposto publicamente nas versões recentes
 * da biblioteca, mas o método ainda existe internamente — por isso usamos
 * reflexão, que é o mesmo truque usado por vários apps de código aberto que
 * dependem do Shizuku para rodar comandos simples.
 */
object ShizukuExec {

    fun isAvailable(): Boolean = try {
        Shizuku.pingBinder()
    } catch (e: Throwable) {
        false
    }

    fun hasPermission(): Boolean = try {
        Shizuku.checkSelfPermission() == PackageManager.PERMISSION_GRANTED
    } catch (e: Throwable) {
        false
    }

    fun run(cmd: String): Result<String> = try {
        val method = Shizuku::class.java.getDeclaredMethod(
            "newProcess",
            Array<String>::class.java,
            Array<String>::class.java,
            String::class.java
        )
        method.isAccessible = true
        @Suppress("UNCHECKED_CAST")
        val process = method.invoke(null, arrayOf("sh", "-c", cmd), null, null) as Process
        process.waitFor()
        val out = process.inputStream.bufferedReader().readText()
        val err = process.errorStream.bufferedReader().readText()
        if (process.exitValue() == 0) {
            Result.success(out.ifBlank { "OK" })
        } else {
            Result.failure(RuntimeException(err.ifBlank { "código de saída ${process.exitValue()}" }))
        }
    } catch (e: Throwable) {
        Result.failure(e)
    }
}
