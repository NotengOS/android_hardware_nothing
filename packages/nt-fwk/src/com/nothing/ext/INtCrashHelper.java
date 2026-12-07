package com.nothing.ext;

import android.app.ApplicationErrorReport;

/* JADX INFO: loaded from: classes4.dex */
public interface INtCrashHelper {
    public static final INtCrashHelper DEFAULT = new INtCrashHelper() { // from class: com.nothing.ext.INtCrashHelper.1
    };

    default boolean uncaughtException(ApplicationErrorReport.CrashInfo crashInfo) {
        return false;
    }
}
