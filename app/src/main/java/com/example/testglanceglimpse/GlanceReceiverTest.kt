package com.example.testglanceglimpse

import android.appwidget.AppWidgetManager
import android.content.Context
import android.content.Intent
import androidx.glance.appwidget.GlanceAppWidget
import androidx.glance.appwidget.GlanceAppWidgetReceiver
import androidx.glance.appwidget.updateAll
import kotlinx.coroutines.GlobalScope
import kotlinx.coroutines.launch
import org.koin.core.component.KoinComponent
import kotlin.getValue

class GlanceReceiverTest : GlanceAppWidgetReceiver(), KoinComponent {
    override val glanceAppWidget: GlanceAppWidget by lazy { GlanceWidgetTest() }

    override fun onReceive(context: Context, intent: Intent) {
        super.onReceive(context, intent)
        val id = intent.getIntExtra("viewId", -1)
        when(id)
        {
            R.id.button_refresh -> {
                println("AQUI button refresh")

                GlobalScope.launch {
                    glanceAppWidget.updateAll(context)
                }
            }
        }
    }

    override fun onUpdate(
        context: Context,
        appWidgetManager: AppWidgetManager,
        appWidgetIds: IntArray
    ) {
        super.onUpdate(context, appWidgetManager, appWidgetIds)
        println("AQUI onUpdate")
        GlobalScope.launch {
            glanceAppWidget.updateAll(context)
        }
    }
}