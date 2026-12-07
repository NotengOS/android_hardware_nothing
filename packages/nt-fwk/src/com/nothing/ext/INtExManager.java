package com.nothing.ext;

import android.app.AppOpsManager;
import android.content.ComponentName;
import android.content.Context;
import android.graphics.drawable.Drawable;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public interface INtExManager {
    public static final INtExManager DEFAULT = new INtExManager() { // from class: com.nothing.ext.INtExManager.1
    };

    default Drawable getIcon(Context context, ComponentName componentName) {
        return null;
    }

    default boolean isCtsRunning() {
        return false;
    }

    default boolean isPrivateAppMediaPlaying() {
        return false;
    }

    default List<AppOpsManager.PackageOps> getPackagesForOps(int[] ops) {
        return new ArrayList();
    }
}
