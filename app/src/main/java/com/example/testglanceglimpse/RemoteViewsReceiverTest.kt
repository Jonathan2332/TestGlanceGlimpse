package com.example.testglanceglimpse

import android.appwidget.AppWidgetManager
import android.appwidget.AppWidgetProvider
import android.content.Context
import android.content.Intent
import android.os.Build
import android.widget.RemoteViews
import androidx.appcompat.content.res.AppCompatResources
import androidx.core.graphics.drawable.toBitmap
import androidx.core.net.toUri
import androidx.core.util.TypedValueCompat.dpToPx
import androidx.core.widget.RemoteViewsCompat

class RemoteViewsReceiverTest : AppWidgetProvider() {

    override fun onUpdate(
        context: Context,
        appWidgetManager: AppWidgetManager,
        appWidgetIds: IntArray
    ) {

        val remoteViews =
            RemoteViews(
                /* packageName = */ context.packageName,
                /* layoutId = */ R.layout.rv_glance_with_stack_view
            )

        /**
         * This not works fine
         */
        val adapterItems =
            RemoteViewsCompat.RemoteCollectionItems.Builder().run {
                repeat(8) { position ->
                    val views = RemoteViews(context.packageName, R.layout.rv_glance_item)

                    val size = dpToPx(65f, context.resources.displayMetrics).toInt()
                    val bitmap = AppCompatResources.getDrawable(context, R.mipmap.ic_launcher)?.toBitmap(size, size)
                    views.setImageViewBitmap(R.id.image_stack_glance, bitmap)
                    addItem(position.toLong(), views)
                }
                build()
            }

        appWidgetIds.forEach { id ->
            val intent = Intent(context.applicationContext, RemoteViewsTestService::class.java).apply {
                putExtra(AppWidgetManager.EXTRA_APPWIDGET_ID, id)
                data = toUri(Intent.URI_INTENT_SCHEME).toUri()
            }

            /**
             * This works fine
             */
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
                val adapterItems =
                    RemoteViews.RemoteCollectionItems.Builder().run {
                        repeat(8) { position ->
                            val views =
                                RemoteViews(
                                    /* packageName = */ context.packageName,
                                    /* layoutId = */ R.layout.rv_glance_item
                                )
                            val size =
                                dpToPx(65f, context.resources.displayMetrics).toInt()
                            val bitmap =
                                AppCompatResources
                                    .getDrawable(context, R.mipmap.ic_launcher)
                                    ?.toBitmap(size, size)
                            views.setImageViewBitmap(R.id.image_stack_glance, bitmap)
                            addItem(position.toLong(), views)
                        }
                        build()
                    }
                remoteViews.setRemoteAdapter(R.id.stack_glance, adapterItems)
            }
            else
            {
                remoteViews.setRemoteAdapter(R.id.stack_glance, intent)
            }
            appWidgetManager.updateAppWidget(id, remoteViews)
        }
    }
}