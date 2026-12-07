package com.nothing.ext;

import android.content.pm.ApplicationInfo;

/* JADX INFO: loaded from: classes4.dex */
public interface INtScrollerManager {
    public static final INtScrollerManager DEFAULT = new INtScrollerManager() { // from class: com.nothing.ext.INtScrollerManager.1
    };
    public static final String OVER_SCROLLER_CONFIG = "over_scroller_config";

    default void hookHandleBindApplication(ApplicationInfo appInfo) {
    }

    default void hookHandleBindApplicationToFrameInsert(ApplicationInfo appInfo) {
    }

    default String getConfig() {
        return null;
    }

    default String getList() {
        return null;
    }

    default String getFrameInsertConfig() {
        return null;
    }

    default String getFrameInsertList() {
        return null;
    }

    default String getPreAnimList() {
        return null;
    }

    default void performResumeActivity(String name, String pkg) {
    }

    default void performStartActivity(String name, String pkg) {
    }

    default void performStop(String name, String pkg) {
    }
}
