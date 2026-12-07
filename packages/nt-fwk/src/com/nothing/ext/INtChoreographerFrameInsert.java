package com.nothing.ext;

import android.view.Choreographer;

/* JADX INFO: loaded from: classes4.dex */
public interface INtChoreographerFrameInsert {
    public static final INtChoreographerFrameInsert DEFAULT = new INtChoreographerFrameInsert() { // from class: com.nothing.ext.INtChoreographerFrameInsert.1
    };

    default void doFrameInsert(long obj, int arg1) {
    }

    default void onChoreographerInit(Choreographer base) {
    }

    default void onDoFrameFinished() {
    }

    default void adjustFrameTimeNanos(long frameTimeNanos, long lastFrameTimeNanos, long startNanos) {
    }

    default void updateFrameIntervalNanos(long frameIntervalNanos) {
    }

    default long getAnimationFrameTimeNanos(Choreographer.FrameData frameData) {
        return 0L;
    }

    default void doPreAnimation(Choreographer.FrameData frameData) {
    }

    default void afterDoCallBacks(Choreographer.FrameData frameData) {
    }

    default boolean isFrameInsertEnable(boolean useVsync) {
        return false;
    }

    default boolean isTimeBackward() {
        return false;
    }

    default boolean getBgStatus() {
        return false;
    }
}
