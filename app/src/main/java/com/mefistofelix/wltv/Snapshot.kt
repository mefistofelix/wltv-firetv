package com.mefistofelix.wltv

import android.content.Context
import java.io.File

/**
 * All the channels shown, in one file (files/channels.snap), read at the start instead of hundreds of list files
 * (561 lists, 44 000 channels took 9 s to read one by one on a Fire TV 4K Max). Valid only for the same lists on, in
 * the same order ([key]). Lines: key, titles (separated by \u0001), then one channel per line, fields separated by tabs.
 */
object Snapshot {
    private fun file(c: Context) = File(c.filesDir, "channels.snap")

    private fun clean(s: String) = s.replace('\t', ' ').replace('\n', ' ').replace('\r', ' ')

    fun write(c: Context, key: String, titles: List<String>, list: List<Channel>) {
        val tmp = File(c.filesDir, "channels.snap.tmp")
        tmp.bufferedWriter().use { w ->
            w.write(clean(key.replace('\n', '\u0002'))); w.write("\n")
            w.write(titles.joinToString("\u0001") { clean(it) }); w.write("\n")
            for (ch in list) {
                w.write(clean(ch.name)); w.write("\t"); w.write(clean(ch.url)); w.write("\t"); w.write(ch.number.toString())
                w.write("\t"); w.write(clean(ch.group)); w.write("\t"); w.write(clean(ch.logo)); w.write("\t")
                w.write(clean(ch.tvgId)); w.write("\t"); w.write(clean(ch.source)); w.write("\t"); w.write(if (ch.lcn) "1" else "0")
                w.write("\n")
            }
        }
        if (!tmp.renameTo(file(c))) { file(c).delete(); tmp.renameTo(file(c)) }
    }

    /** (titles, channels) saved for [key], or null. */
    fun read(c: Context, key: String): Pair<List<String>, List<Channel>>? = runCatching {
        val f = file(c)
        if (!f.exists()) return null
        f.bufferedReader().use { r ->
            if (r.readLine() != clean(key.replace('\n', '\u0002'))) return null
            val titles = r.readLine()?.split('\u0001')?.filter { it.isNotEmpty() } ?: return null
            val out = ArrayList<Channel>()
            while (true) {
                val line = r.readLine() ?: break
                val p = line.split('\t')
                if (p.size < 8) continue
                out += Channel(p[0], p[1], p[2].toIntOrNull() ?: 0, p[3], p[4], p[5], p[6], p[7] == "1")
            }
            if (out.isEmpty()) null else titles to out
        }
    }.getOrNull()

    fun delete(c: Context) { file(c).delete() }
}
