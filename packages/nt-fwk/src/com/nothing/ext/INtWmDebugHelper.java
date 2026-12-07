package com.nothing.ext;

import android.content.Context;

/* JADX INFO: loaded from: classes4.dex */
public interface INtWmDebugHelper {
    public static final INtWmDebugHelper DEFAULT = new INtWmDebugHelper() { // from class: com.nothing.ext.INtWmDebugHelper.1
    };

    default long screenshotWithDump(Context context, int pid) {
        return 0L;
    }
}
