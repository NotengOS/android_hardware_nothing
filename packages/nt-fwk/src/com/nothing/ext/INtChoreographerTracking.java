package com.nothing.ext;

/* JADX INFO: loaded from: classes4.dex */
public interface INtChoreographerTracking {
    public static final INtChoreographerTracking DEFAULT = new INtChoreographerTracking() { // from class: com.nothing.ext.INtChoreographerTracking.1
    };

    default void startTrack(String tag) {
    }

    default void doFrame(long skippedFrames, long jitterNanos, long frameIntervalNanos) {
    }

    default void endTrack() {
    }

    default void release() {
    }
}
