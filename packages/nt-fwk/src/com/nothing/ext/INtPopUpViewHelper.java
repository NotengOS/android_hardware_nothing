package com.nothing.ext;

import android.app.WindowConfiguration;
import android.content.Context;
import android.graphics.Rect;
import android.view.ViewRootImpl;
import android.view.WindowManager;

/* JADX INFO: loaded from: classes4.dex */
public interface INtPopUpViewHelper {
    public static final INtPopUpViewHelper DEFAULT = new INtPopUpViewHelper() { // from class: com.nothing.ext.INtPopUpViewHelper.1
    };

    default boolean canResizeTask(int windowingMode) {
        return false;
    }

    default boolean canReceiveKeys(int windowingMode) {
        return true;
    }

    default boolean isNtPopUpView(int windowingMode) {
        return false;
    }

    default boolean isNtPinnedWindow(int windowingMode) {
        return false;
    }

    default boolean isNtWindowform(int windowingMode) {
        return false;
    }

    default int configurationDiff(boolean publicOnly, WindowConfiguration wc, WindowConfiguration other) {
        return 0;
    }

    default int computeCutoutMode(WindowManager.LayoutParams attrs, int windowingMode) {
        return attrs.layoutInDisplayCutoutMode;
    }

    default void computeFrames(WindowManager.LayoutParams attrs, int windowingMode, Rect windowBounds, Rect outParentFrame, Rect outDisplayFrame) {
    }

    default boolean skipCheckConsumingStatusBar(Context context) {
        return false;
    }

    default boolean forceConsumingStatusBar(Context context, ViewRootImpl viewRoot) {
        return false;
    }
}
