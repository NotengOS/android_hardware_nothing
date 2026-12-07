package com.nothing.ext;

import android.view.MotionEvent;

/* JADX INFO: loaded from: classes4.dex */
public interface INtViewImpl {
    public static final INtViewImpl DEFAULT = new INtViewImpl() { // from class: com.nothing.ext.INtViewImpl.1
    };

    default void onScrollChanged() {
    }

    default void onDispatchTouchEvent(MotionEvent ev) {
    }
}
