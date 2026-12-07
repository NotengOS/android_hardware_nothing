package com.nothing.ext;

import android.content.Context;
import android.os.Bundle;
import com.nothing.thermal.NtThermalMitigationCallback;
import com.nothing.thermal.ThermalInfo;
import java.util.List;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes4.dex */
public interface INtAdvancedThermalManager {
    public static final INtAdvancedThermalManager DEFAULT = new INtAdvancedThermalManager() { // from class: com.nothing.ext.INtAdvancedThermalManager.1
        @Override // com.nothing.ext.INtAdvancedThermalManager
        public void setContext(Context context) {
        }

        @Override // com.nothing.ext.INtAdvancedThermalManager
        public void registerThermalEventCallback(NtThermalMitigationCallback callback, Executor executor) {
        }

        @Override // com.nothing.ext.INtAdvancedThermalManager
        public void unRegisterThermalEventCallback(NtThermalMitigationCallback callback) {
        }

        @Override // com.nothing.ext.INtAdvancedThermalManager
        public void notifyThermalStatusUpdate(List<ThermalInfo> thermalInfos, Bundle extra) {
        }

        @Override // com.nothing.ext.INtAdvancedThermalManager
        public void retrieveCachedConfig(List<ThermalInfo> infos, Bundle extras) {
        }
    };

    void notifyThermalStatusUpdate(List<ThermalInfo> list, Bundle bundle);

    void registerThermalEventCallback(NtThermalMitigationCallback ntThermalMitigationCallback, Executor executor);

    void retrieveCachedConfig(List<ThermalInfo> list, Bundle bundle);

    void setContext(Context context);

    void unRegisterThermalEventCallback(NtThermalMitigationCallback ntThermalMitigationCallback);
}
