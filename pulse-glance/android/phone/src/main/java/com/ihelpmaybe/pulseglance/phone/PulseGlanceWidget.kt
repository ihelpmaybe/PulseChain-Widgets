package com.ihelpmaybe.pulseglance.phone

import android.app.PendingIntent
import android.appwidget.AppWidgetManager
import android.appwidget.AppWidgetProvider
import android.content.ComponentName
import android.content.Context
import android.content.Intent
import android.widget.RemoteViews
import com.ihelpmaybe.pulseglance.GlanceClient
import com.ihelpmaybe.pulseglance.GlancePayload
import java.util.Locale

class PulseGlanceWidget : AppWidgetProvider() {
    override fun onEnabled(context: Context) {
        GlanceRefreshWorker.schedule(context)
    }

    override fun onUpdate(context: Context, manager: AppWidgetManager, ids: IntArray) {
        GlanceRefreshWorker.schedule(context)
        val pending = goAsync()
        Thread {
            try {
                val glance = GlanceClient.load(WatchlistStore.load(context))
                push(context, glance, manager, ids)
            } finally {
                pending.finish()
            }
        }.start()
    }

    companion object {
        fun push(context: Context, glance: GlancePayload) {
            val manager = AppWidgetManager.getInstance(context)
            val ids = manager.getAppWidgetIds(ComponentName(context, PulseGlanceWidget::class.java))
            if (ids.isEmpty()) return
            push(context, glance, manager, ids)
        }

        private fun push(context: Context, glance: GlancePayload, manager: AppWidgetManager, ids: IntArray) {
            val views = render(context, glance)
            ids.forEach { id -> manager.updateAppWidget(id, views) }
        }

        private fun render(context: Context, glance: GlancePayload): RemoteViews {
            val views = RemoteViews(context.packageName, R.layout.widget_glance)
            views.setTextViewText(R.id.hex_label, friendlyLabel(glance.hexLabel))
            views.setTextViewText(R.id.hex_primary, compactPrice(glance.hexPrimary))
            views.setTextViewText(R.id.hex_secondary, compactChange(glance.hexChange24h))
            views.setTextColor(R.id.hex_secondary, changeColor(context, glance.hexChange24h))

            views.setTextViewText(R.id.pls_label, friendlyLabel(glance.plsLabel))
            views.setTextViewText(R.id.pls_primary, compactPrice(glance.plsPrimary))
            views.setTextViewText(R.id.pls_secondary, compactChange(glance.plsChange24h))
            views.setTextColor(R.id.pls_secondary, changeColor(context, glance.plsChange24h))

            views.setTextViewText(R.id.chain_label, "Pulse")
            views.setTextViewText(R.id.chain_primary, glance.chainWord())
            views.setTextColor(
                R.id.chain_primary,
                when (glance.chainStatus) {
                    "up" -> context.getColor(R.color.pulse_cyan)
                    "degraded" -> context.getColor(R.color.hex_orange)
                    "down" -> context.getColor(R.color.hex_hot)
                    else -> context.getColor(R.color.ink)
                },
            )
            views.setTextViewText(
                R.id.chain_secondary,
                if (glance.blockAgeSec == null) "—" else "${glance.blockAgeSec}s",
            )

            val open = Intent(context, MainActivity::class.java)
            val tap = PendingIntent.getActivity(
                context,
                0,
                open,
                PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE,
            )
            views.setOnClickPendingIntent(R.id.widget_root, tap)
            return views
        }

        /** Keep the whole price readable on a home tile — no ellipsis into zeros. */
        private fun compactPrice(formatted: String): String {
            if (formatted == "—" || formatted == "…") return formatted
            val raw = formatted.removePrefix("$").replace(",", "")
            val n = raw.toDoubleOrNull() ?: return formatted
            return when {
                n >= 1.0 -> String.format(Locale.US, "$%,.2f", n)
                n >= 0.0001 -> {
                    val s = String.format(Locale.US, "%.6f", n).trimEnd('0').trimEnd('.')
                    "$$s"
                }
                else -> {
                    // 0.00000418 → $0.0000042 (7–8 sig digits, still short)
                    val s = String.format(Locale.US, "%.8f", n).trimEnd('0').trimEnd('.')
                    "$$s"
                }
            }
        }

        private fun compactChange(change: Double?): String {
            if (change == null) return "—"
            val sign = if (change > 0) "+" else if (change < 0) "" else ""
            return String.format(Locale.US, "%s%.1f%%", sign, change)
        }

        private fun changeColor(context: Context, change: Double?): Int {
            val id = when {
                change == null -> R.color.muted
                change > 0 -> R.color.pos
                change < 0 -> R.color.neg
                else -> R.color.muted
            }
            return context.getColor(id)
        }

        private fun friendlyLabel(raw: String): String = when (raw.uppercase()) {
            "WPLS" -> "PLS"
            else -> raw
        }
    }
}
