package com.nothing.onlineconfig;

import android.content.ContentResolver;
import android.content.Context;
import android.database.ContentObserver;
import android.os.Handler;
import android.util.Slog;
import com.nothing.INtExtFactory;
import com.nothing.NtExtFactory;
import com.nothing.ext.INtOnlineConfig;
import org.json.JSONArray;

/* JADX INFO: loaded from: classes4.dex */
public class ConfigObserver extends ContentObserver {
    private static final String TAG = "ConfigObserver";
    private ConfigGrabber mConfigGrabber;
    private ConfigUpdater mConfigUpdater;
    private ContentResolver mResolver;

    public interface ConfigUpdater {
        void updateConfig(JSONArray jSONArray);
    }

    public ConfigObserver(Context context, Handler handler, ConfigUpdater configUpdater, String projectName) {
        super(handler);
        this.mResolver = null;
        this.mConfigUpdater = null;
        this.mConfigGrabber = null;
        this.mConfigGrabber = new ConfigGrabber(context, projectName);
        this.mConfigUpdater = configUpdater;
        this.mResolver = context.getContentResolver();
    }

    public void register() {
        try {
            INtOnlineConfig onlineConfig = (INtOnlineConfig) NtExtFactory.getOrCreate(INtExtFactory.ExtType.NT_ONLINE_CONFIG);
            if (onlineConfig != null) {
                onlineConfig.registerContentObserver(this.mResolver, this.mConfigGrabber.getProjectName(), false, this);
            }
        } catch (RuntimeException e) {
            Slog.w(TAG, "Online config observer unavailable; continuing without it", e);
        }
    }

    public void unregister() {
        if (this.mResolver == null) {
            return;
        }
        try {
            this.mResolver.unregisterContentObserver(this);
        } catch (RuntimeException e) {
            Slog.w(TAG, "Unable to unregister online config observer", e);
        }
    }

    @Override // android.database.ContentObserver
    public void onChange(boolean selfChange) {
        if (this.mConfigUpdater == null) {
            return;
        }
        try {
            this.mConfigUpdater.updateConfig(this.mConfigGrabber.grabConfig());
        } catch (RuntimeException e) {
            Slog.w(TAG, "Unable to apply online config update", e);
        }
    }
}
