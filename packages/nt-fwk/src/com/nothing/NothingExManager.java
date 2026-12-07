package com.nothing;

import android.app.AppOpsManager;
import android.content.ComponentName;
import android.content.Context;
import android.graphics.drawable.Drawable;
import com.nothing.ext.INtExManager;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class NothingExManager implements INtExManager {
    private static final String TAG = "NothingExManager";
    private static volatile NothingExManager mInstance = null;

    private NothingExManager() {
    }

    public static NothingExManager getInstance() {
        if (mInstance == null) {
            synchronized (NothingExManager.class) {
                if (mInstance == null) {
                    mInstance = new NothingExManager();
                }
            }
        }
        return mInstance;
    }

    @Override // com.nothing.ext.INtExManager
    public Drawable getIcon(Context context, ComponentName name) {
        return ((INtExManager) NtExtFactory.getOrCreate(INtExtFactory.ExtType.NT_EX_MANAGER)).getIcon(context, name);
    }

    @Override // com.nothing.ext.INtExManager
    public boolean isCtsRunning() {
        return ((INtExManager) NtExtFactory.getOrCreate(INtExtFactory.ExtType.NT_EX_MANAGER)).isCtsRunning();
    }

    @Override // com.nothing.ext.INtExManager
    public boolean isPrivateAppMediaPlaying() {
        return ((INtExManager) NtExtFactory.getOrCreate(INtExtFactory.ExtType.NT_EX_MANAGER)).isPrivateAppMediaPlaying();
    }

    @Override // com.nothing.ext.INtExManager
    public List<AppOpsManager.PackageOps> getPackagesForOps(int[] ops) {
        return ((INtExManager) NtExtFactory.getOrCreate(INtExtFactory.ExtType.NT_EX_MANAGER)).getPackagesForOps(ops);
    }
}
