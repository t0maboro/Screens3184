package com.customnativecomponent

import com.customnativecomponent.ReactCustomNativeComponentManager
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.module.annotations.ReactModule;
import com.facebook.react.uimanager.SimpleViewManager;
import com.facebook.react.uimanager.ThemedReactContext;
import com.facebook.react.uimanager.ViewManagerDelegate;
import com.facebook.react.uimanager.annotations.ReactProp;
import com.facebook.react.viewmanagers.CustomNativeComponentManagerInterface;
import com.facebook.react.viewmanagers.CustomNativeComponentManagerDelegate;

@ReactModule(name = ReactCustomNativeComponentManager.REACT_CLASS)
class ReactCustomNativeComponentManager(context: ReactApplicationContext) : SimpleViewManager<ReactCustomNativeComponent>(), CustomNativeComponentManagerInterface<ReactCustomNativeComponent> {
  private val delegate: CustomNativeComponentManagerDelegate<ReactCustomNativeComponent, ReactCustomNativeComponentManager> =
    CustomNativeComponentManagerDelegate(this)

  override fun getDelegate(): ViewManagerDelegate<ReactCustomNativeComponent> = delegate

  override fun getName(): String = REACT_CLASS

  override fun createViewInstance(context: ThemedReactContext): ReactCustomNativeComponent = ReactCustomNativeComponent(context)

    override fun addEventEmitters(reactContext: ThemedReactContext, view: ReactCustomNativeComponent) {
        super.addEventEmitters(reactContext, view)
        view.onViewManagerAddEventEmitters()
    }

  companion object {
    const val REACT_CLASS = "CustomNativeComponent"
  }
}
