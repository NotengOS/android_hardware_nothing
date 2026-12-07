package com.nothing.ext;

import android.content.Context;

/* JADX INFO: loaded from: classes4.dex */
public interface INtTrackingUtils {
    public static final INtTrackingUtils DEFAULT = new INtTrackingUtils() { // from class: com.nothing.ext.INtTrackingUtils.1
    };

    default void init(Context context) {
    }

    default void recordAppInstall(Context context, String packageName, String source) {
    }

    default void recordAppUnInstall(String packageName, String source) {
    }

    default void recordOtaSendNotificationEvent(String key) {
    }

    default void recordOtaNotificationLaunchEvent(String key) {
    }

    default void recordInstallError(String pkg, int error) {
    }
}
