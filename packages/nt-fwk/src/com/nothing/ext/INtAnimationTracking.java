package com.nothing.ext;

/* JADX INFO: loaded from: classes4.dex */
public interface INtAnimationTracking {
    public static final INtAnimationTracking DEFAULT = new INtAnimationTracking() { // from class: com.nothing.ext.INtAnimationTracking.1
    };

    default void startTrack() {
    }

    default void doFrame(long frameTime) {
    }

    default void notifyEnd() {
    }

    default void endTrack() {
    }
}
