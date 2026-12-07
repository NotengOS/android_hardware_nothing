package com.nothing.ext;

import android.content.Context;
import android.content.res.Configuration;
import android.view.InputEvent;
import android.view.MotionEvent;
import android.view.Surface;
import android.view.ViewRootImpl;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public interface INtViewRootImpl {
    public static final INtViewRootImpl DEFAULT = new INtViewRootImpl() { // from class: com.nothing.ext.INtViewRootImpl.1
    };

    default void init(ViewRootImpl viewRootImpl) {
    }

    default void handleAppVisibility(boolean visible) {
    }

    default void performConfigurationChange(Configuration overrideConfig) {
    }

    default void onInputEvent(InputEvent event) {
    }

    default List<String> getForceConsumingStatusBarWhiteList() {
        return null;
    }

    default void checkDebugBarrier(Context context) {
    }

    default void scheduleTraversals(ViewRootImpl viewRootImpl) {
    }

    default boolean processPointerEvent(MotionEvent event) {
        return false;
    }

    default boolean getBgStatus() {
        return false;
    }

    default void checkBufferCount() {
    }

    default void setBufferCount(Surface surface) {
    }
}
