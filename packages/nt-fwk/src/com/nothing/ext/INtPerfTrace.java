package com.nothing.ext;

/* JADX INFO: loaded from: classes4.dex */
public interface INtPerfTrace {
    public static final INtPerfTrace DEFAULT = new INtPerfTrace() { // from class: com.nothing.ext.INtPerfTrace.1
    };

    default void recordTraceIfNeed(boolean isFirstFrame, long skippedFrame, long frameInterval) {
    }
}
