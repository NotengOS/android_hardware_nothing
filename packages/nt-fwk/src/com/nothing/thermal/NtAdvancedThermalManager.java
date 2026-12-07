package com.nothing.thermal;

import android.content.Context;
import android.os.Bundle;
import com.nothing.INtExtFactory;
import com.nothing.NtExtFactory;
import com.nothing.ext.INtAdvancedThermalManager;
import java.util.List;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes4.dex */
public class NtAdvancedThermalManager {
    public static final String EXTRA_KEY_MITIGATE_THERMAL_LEVEL = "thermalLevel";
    public static final String EXTRA_KEY_MITIGATE_THERMAL_TEMP = "thermalTemp";
    public static final String EXTRA_KEY_SCENE = "scene";
    public static final String EXTRA_KEY_TOP_APP = "topApp";
    public static final String EXTRA_KEY_TOP_APP_CATEGORY = "category";
    private static final String TAG = "NtAdvancedThermalManager";
    private static NtAdvancedThermalManager sInstance;
    private final INtAdvancedThermalManager mImpl = (INtAdvancedThermalManager) NtExtFactory.getOrCreate(INtExtFactory.ExtType.NT_ADVANCED_THERMAL_MANAGER);

    public static synchronized NtAdvancedThermalManager getInstance(Context context) {
        if (sInstance == null) {
            sInstance = new NtAdvancedThermalManager(context);
        }
        return sInstance;
    }

    private NtAdvancedThermalManager(Context context) {
        this.mImpl.setContext(context.getApplicationContext());
    }

    public void registerThermalEventCallback(NtThermalMitigationCallback callback, Executor executor) {
        this.mImpl.registerThermalEventCallback(callback, executor);
    }

    public void retrieveCachedConfig(List<ThermalInfo> infos, Bundle extras) {
        this.mImpl.retrieveCachedConfig(infos, extras);
    }

    public void notifyThermalStatusUpdate(List<ThermalInfo> thermalInfos, Bundle extra) {
        this.mImpl.notifyThermalStatusUpdate(thermalInfos, extra);
    }

    public void unRegisterThermalEventCallback(NtThermalMitigationCallback callback) {
        this.mImpl.unRegisterThermalEventCallback(callback);
    }
}
