package com.nothing.ext;

import android.util.IndentingPrintWriter;
import android.view.InputEvent;
import android.view.InputEventReceiver;

/* JADX INFO: loaded from: classes4.dex */
public interface INtInputLog {
    public static final INtInputLog DEFAULT = new INtInputLog() { // from class: com.nothing.ext.INtInputLog.1
    };

    default void updateDynamicLogStatus(InputEventReceiver receiver) {
    }

    default void debugInputEvent(String tag, InputEvent event, String detail) {
    }

    default void debugInputLogD(String tag, String detail) {
    }

    default boolean dumpForNativeNtLog(String[] args, IndentingPrintWriter ipw) {
        return false;
    }
}
