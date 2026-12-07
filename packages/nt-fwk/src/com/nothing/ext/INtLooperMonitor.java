package com.nothing.ext;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.Printer;

/* JADX INFO: loaded from: classes4.dex */
public interface INtLooperMonitor {
    public static final INtLooperMonitor DEFAULT = new INtLooperMonitor() { // from class: com.nothing.ext.INtLooperMonitor.1
    };

    default void startMonitor(Looper looper, Thread t) {
    }

    default void stopMonitor() {
    }

    default void sessionStart(Message msg) {
    }

    default void sessionEnd() {
    }

    default void dumpCurrent(Printer pw, String prefix, Handler h) {
    }

    default boolean needOverrideDispatchThresholdMs(long origin, boolean isMainLooper) {
        return false;
    }

    default long getSlowDispatchThresholdMs() {
        return 0L;
    }

    default boolean skipPrintLogging(int uid) {
        return false;
    }
}
