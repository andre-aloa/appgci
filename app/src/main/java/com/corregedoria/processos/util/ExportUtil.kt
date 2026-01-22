package com.corregedoria.processos.util

import android.content.Context
import com.corregedoria.processos.data.ProcessEntity
import java.io.File

object ExportUtil {

    fun exportCsv(context: Context, list: List<ProcessEntity>): File {
        val file = File(context.getExternalFilesDir(null), "processos.csv")
        file.printWriter().use { out ->
            out.println("Numero;Interessado;Tipo;Status;Prazo")
            list.forEach {
                out.println(
                    "${it.numero};${it.interessado};${it.tipo};${it.status};${it.prazoFinal}"
                )
            }
        }
        return file
    }
}