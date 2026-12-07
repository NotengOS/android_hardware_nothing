package com.nothing.ext;

import android.view.MotionEvent;

/* JADX INFO: loaded from: classes4.dex */
public interface INtMotionEvent {
    public static final INtMotionEvent DEFAULT = new INtMotionEvent() { // from class: com.nothing.ext.INtMotionEvent.1
    };

    default void obtain(MotionEvent ev) {
    }

    default void setRawDisplayOffset(float x, float y) {
    }

    default void setRawDisplayScale(float x, float y) {
    }

    default float covertRawValue(float origin, int axis) {
        return origin;
    }
}
