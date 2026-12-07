package com.nothing.ext;

import android.content.pm.ApplicationInfo;
import android.os.Bundle;
import android.os.Parcel;

/* JADX INFO: loaded from: classes4.dex */
public interface INtApplicationInfo {
    public static final INtApplicationInfo DEFAULT = new INtApplicationInfo() { // from class: com.nothing.ext.INtApplicationInfo.1
    };

    default void init(ApplicationInfo refApplicationInfo) {
    }

    default void init(ApplicationInfo refApplicationInfo, ApplicationInfo origin) {
    }

    default void init(ApplicationInfo refApplicationInfo, Parcel source) {
    }

    default void writeToParcel(Parcel dest, int flags, String pkg) {
    }

    default void setOverScrollExtraBundle(Bundle bundle) {
    }

    default void setFrameInsertExtraBundle(Bundle bundle) {
    }

    default Bundle getOverScrollExtraBundle() {
        return null;
    }

    default Bundle getFrameInsertExtraBundle() {
        return null;
    }

    default ApplicationInfo getApplicationInfo() {
        return null;
    }
}
