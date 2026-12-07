package com.nothing.ext;

import android.content.ContentResolver;
import android.database.ContentObserver;
import org.json.JSONArray;

/* JADX INFO: loaded from: classes4.dex */
public interface INtOnlineConfig {
    public static final INtOnlineConfig DEFAULT = new INtOnlineConfig() { // from class: com.nothing.ext.INtOnlineConfig.1
    };

    default JSONArray grabConfig(ContentResolver resolver, String projectName) {
        return new JSONArray();
    }

    default void registerContentObserver(ContentResolver resolver, String projectName, boolean notifyForDescendants, ContentObserver observer) {
    }
}
