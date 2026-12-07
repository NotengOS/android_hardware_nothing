package com.nothing.onlineconfig;

import android.content.ContentResolver;
import android.content.Context;
import android.util.Slog;
import com.nothing.INtExtFactory;
import com.nothing.NtExtFactory;
import com.nothing.ext.INtOnlineConfig;
import org.json.JSONArray;

/* JADX INFO: loaded from: classes4.dex */
public class ConfigGrabber {
    private static final String TAG = "ConfigGrabber";
    private final String mProjectName;
    private final ContentResolver mResolver;

    public ConfigGrabber(Context context, String projectName) {
        this.mProjectName = projectName;
        this.mResolver = context.getContentResolver();
    }

    public JSONArray grabConfig() {
        try {
            INtOnlineConfig onlineConfig = (INtOnlineConfig) NtExtFactory.getOrCreate(INtExtFactory.ExtType.NT_ONLINE_CONFIG);
            JSONArray config = onlineConfig != null ? onlineConfig.grabConfig(this.mResolver, this.mProjectName) : null;
            return config != null ? config : new JSONArray();
        } catch (RuntimeException e) {
            Slog.w(TAG, "Online config unavailable for " + this.mProjectName + "; using empty config", e);
            return new JSONArray();
        }
    }

    String getProjectName() {
        return this.mProjectName;
    }
}
