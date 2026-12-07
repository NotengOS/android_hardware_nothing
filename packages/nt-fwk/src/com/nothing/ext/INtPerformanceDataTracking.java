package com.nothing.ext;

/* JADX INFO: loaded from: classes4.dex */
public interface INtPerformanceDataTracking {
    public static final INtPerformanceDataTracking DEFAULT = new INtPerformanceDataTracking() { // from class: com.nothing.ext.INtPerformanceDataTracking.1
    };

    default void recordSkipedFramesIfNeeded(boolean isFirstFrame, long skippedFrame, long frameInterval) {
    }
}
