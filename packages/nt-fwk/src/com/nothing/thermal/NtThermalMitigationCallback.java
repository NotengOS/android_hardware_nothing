package com.nothing.thermal;

import android.os.Bundle;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public abstract class NtThermalMitigationCallback {
    public final String[] units;

    public abstract void onThermalStatus(List<ThermalInfo> list, Bundle bundle);

    protected NtThermalMitigationCallback(String[] u) {
        this.units = u;
    }
}
