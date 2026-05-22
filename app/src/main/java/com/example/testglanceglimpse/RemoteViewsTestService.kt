package com.example.testglanceglimpse

import android.content.Intent
import android.widget.RemoteViews
import android.widget.RemoteViewsService
import androidx.appcompat.content.res.AppCompatResources
import androidx.core.graphics.drawable.toBitmap
import androidx.core.util.TypedValueCompat.dpToPx

class RemoteViewsTestService : RemoteViewsService() {
    override fun onGetViewFactory(p0: Intent?): RemoteViewsFactory? {
        return object : RemoteViewsFactory {
            override fun getCount(): Int {
                return 8
            }

            override fun getItemId(p0: Int): Long {
                return p0.toLong()
            }

            override fun getLoadingView(): RemoteViews? {
                return null
            }

            override fun getViewAt(p0: Int): RemoteViews {
                return RemoteViews(packageName, R.layout.rv_glance_item).apply {
                    val size = dpToPx(65f, resources.displayMetrics).toInt()
                    val bitmap = AppCompatResources.getDrawable(this@RemoteViewsTestService, R.mipmap.ic_launcher)?.toBitmap(size, size)
                    setImageViewBitmap(R.id.image_stack_glance, bitmap)
                }
            }

            override fun getViewTypeCount(): Int {
                return 1
            }

            override fun hasStableIds(): Boolean {
                return true
            }

            override fun onCreate() {

            }

            override fun onDataSetChanged() {

            }

            override fun onDestroy() {

            }
        }
    }
}