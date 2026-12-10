package com.ihelpmaybe.pulseglance.phone

import android.content.Context
import com.ihelpmaybe.pulseglance.WatchItem
import org.json.JSONArray
import org.json.JSONObject

/** On-device watchlist. Defaults to HEX + PLS until the user edits. */
object WatchlistStore {
    private const val PREFS = "pulse_glance"
    private const val KEY = "watchlist_v1"
    const val MAX = 8

    fun load(context: Context): List<WatchItem> {
        val raw = prefs(context).getString(KEY, null) ?: return WatchItem.DEFAULTS
        return runCatching { parse(raw) }.getOrDefault(WatchItem.DEFAULTS)
            .ifEmpty { WatchItem.DEFAULTS }
    }

    fun save(context: Context, items: List<WatchItem>) {
        val trimmed = items.distinctBy { it.key }.take(MAX)
        val arr = JSONArray()
        trimmed.forEach { item ->
            arr.put(
                JSONObject()
                    .put("chainId", item.chainId)
                    .put("address", item.address)
                    .put("label", item.label)
                    .put("pairUrl", item.pairUrl),
            )
        }
        prefs(context).edit().putString(KEY, arr.toString()).apply()
    }

    fun add(context: Context, item: WatchItem): List<WatchItem> {
        val next = (load(context) + item).distinctBy { it.key }.take(MAX)
        save(context, next)
        return next
    }

    fun remove(context: Context, key: String): List<WatchItem> {
        val next = load(context).filterNot { it.key == key }
        save(context, next.ifEmpty { WatchItem.DEFAULTS })
        return load(context)
    }

    fun reset(context: Context): List<WatchItem> {
        save(context, WatchItem.DEFAULTS)
        return WatchItem.DEFAULTS
    }

    private fun prefs(context: Context) =
        context.getSharedPreferences(PREFS, Context.MODE_PRIVATE)

    private fun parse(raw: String): List<WatchItem> {
        val arr = JSONArray(raw)
        val out = ArrayList<WatchItem>(arr.length())
        for (i in 0 until arr.length()) {
            val obj = arr.optJSONObject(i) ?: continue
            val chainId = obj.optString("chainId")
            val address = obj.optString("address")
            val label = obj.optString("label").ifBlank { "TOKEN" }
            if (chainId.isBlank() || address.isBlank()) continue
            val pairUrl = obj.optString("pairUrl", "").ifEmpty { null }
            out.add(WatchItem(chainId, address, label, pairUrl))
        }
        return out
    }
}
