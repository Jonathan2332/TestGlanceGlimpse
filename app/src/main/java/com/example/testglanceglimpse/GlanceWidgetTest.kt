package com.example.testglanceglimpse

import android.annotation.SuppressLint
import android.appwidget.AppWidgetManager
import android.content.Context
import android.content.Intent
import android.widget.RemoteViews
import androidx.appcompat.content.res.AppCompatResources
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.unit.Density
import androidx.compose.ui.unit.dp
import androidx.core.graphics.drawable.toBitmap
import androidx.core.net.toUri
import androidx.core.util.TypedValueCompat.dpToPx
import androidx.core.widget.RemoteViewsCompat
import androidx.glance.GlanceId
import androidx.glance.GlanceModifier
import androidx.glance.appwidget.AndroidRemoteViews
import androidx.glance.appwidget.GlanceAppWidget
import androidx.glance.appwidget.GlanceAppWidgetManager
import androidx.glance.appwidget.provideContent
import androidx.glance.layout.Box
import androidx.glance.layout.fillMaxSize
import androidx.glance.layout.fillMaxWidth
import androidx.glance.layout.size
import androidx.glance.state.GlanceStateDefinition
import androidx.glance.state.PreferencesGlanceStateDefinition
import dev.gonodono.glimpse.remoteadapter.rememberStackViewState
import dev.gonodono.glimpse.remoteadapter.remoteAdapter
import org.koin.core.component.KoinComponent
import kotlin.run

class GlanceWidgetTest : GlanceAppWidget(), KoinComponent {

    override val stateDefinition: GlanceStateDefinition<*>
        get() = PreferencesGlanceStateDefinition

    override suspend fun provideGlance(
        context: Context,
        id: GlanceId
    ) {
        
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

        provideContent {
            CompositionLocalProvider(LocalDensity provides Density(context)) {
                MyWidget(context, id, adapterItems)
            }
        }
    }

    @SuppressLint("RestrictedApi")
    @Composable
    private fun MyWidget(context: Context, id: GlanceId, adapterItems: RemoteViewsCompat.RemoteCollectionItems) {

        val appWidgetId = GlanceAppWidgetManager(context.applicationContext).getAppWidgetId(id)

        /**
         * This works fine
         */
//        val intent = Intent(context.applicationContext, RemoteViewsTestService::class.java).apply {
//            putExtra(AppWidgetManager.EXTRA_APPWIDGET_ID, appWidgetId)
//            data = toUri(Intent.URI_INTENT_SCHEME).toUri()
//        }

        val remoteViews = RemoteViews(context.applicationContext.packageName, R.layout.rv_glance_with_stack_view)

        /**
         * This not works fine
         */
//        val adapterItems =
//            RemoteViewsCompat.RemoteCollectionItems.Builder().run {
//                repeat(8) { position ->
//                    val views = RemoteViews(context.packageName, R.layout.rv_glance_item)
//
//                    val size = dpToPx(65f, context.resources.displayMetrics).toInt()
//                    val bitmap = AppCompatResources.getDrawable(context, R.mipmap.ic_launcher)?.toBitmap(size, size)
//                    views.setImageViewBitmap(R.id.image_stack_glance, bitmap)
//                    addItem(position.toLong(), views)
//                }
//                build()
//            }

        Box(GlanceModifier.fillMaxSize()) {
            val stackState = rememberStackViewState(R.id.stack_glance, adapterItems)

            AndroidRemoteViews(
                remoteViews = remoteViews,
                modifier = GlanceModifier
                    .remoteAdapter(stackState)
                    .fillMaxWidth()
                    .size(180.dp)
            )
        }
    }
}