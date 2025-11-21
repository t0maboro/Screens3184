package com.customnativecomponent

import android.os.Handler
import android.os.Looper
import android.util.Log
import android.view.View
import com.facebook.react.uimanager.PixelUtil.pxToDp
import com.facebook.react.uimanager.ThemedReactContext
import com.facebook.react.views.view.ReactViewGroup

class ReactCustomNativeComponent(
  private val reactContext: ThemedReactContext
) : ReactViewGroup(reactContext), View.OnLayoutChangeListener {

  internal lateinit var eventEmitter: CustomNativeComponentEventEmitter

  private val handler = Handler(Looper.getMainLooper())
  private var simulatedHeight = 0

  private val layoutRunnable = object : Runnable {
    override fun run() {
      simulatedHeight += 10

      onLayoutChange(
        this@ReactCustomNativeComponent,
        0, 0, 0, simulatedHeight,
        0, 0, 0, simulatedHeight - 10
      )

      if(simulatedHeight < 100) {
        handler.postDelayed(this, 5)
      }
    }
  }

  internal fun onViewManagerAddEventEmitters() {
    eventEmitter = CustomNativeComponentEventEmitter(reactContext, id)
  }

  override fun onAttachedToWindow() {
    super.onAttachedToWindow()
    addOnLayoutChangeListener(this)
    handler.post(layoutRunnable)
  }

  override fun onDetachedFromWindow() {
    super.onDetachedFromWindow()
    removeOnLayoutChangeListener(this)
    handler.removeCallbacks(layoutRunnable)
  }

  override fun onLayoutChange(
    v: View?,
    left: Int,
    top: Int,
    right: Int,
    bottom: Int,
    oldLeft: Int,
    oldTop: Int,
    oldRight: Int,
    oldBottom: Int
  ) {
    val height = (bottom - top).pxToDp().toInt()
    Log.d("ReactNativeJS", "emitting from native ${height}")
    emitBottomNavigationViewHeight(height)
  }

  private fun emitBottomNavigationViewHeight(height: Int) {
    eventEmitter.emitOnNativeLayout(height)
  }
}