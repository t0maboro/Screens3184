package com.customnativecomponent

import com.facebook.react.bridge.ReactContext
import com.customnativecomponent.BaseEventEmitter
import com.customnativecomponent.CustomNativeComponentNativeLayoutEvent

internal class CustomNativeComponentEventEmitter(reactContext: ReactContext, viewTag: Int) : BaseEventEmitter(reactContext, viewTag) {
    fun emitOnNativeLayout(tabBarHeight: Int) {
        reactEventDispatcher.dispatchEvent(CustomNativeComponentNativeLayoutEvent(surfaceId, viewTag, tabBarHeight))
    }
}