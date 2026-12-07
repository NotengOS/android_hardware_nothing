package com.nothing;

import android.content.Intent;
import android.content.pm.ResolveInfo;
import com.nothing.ext.INtDualAppsManager;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class DualAppsManager {
    private static final String TAG = "DualAppsManager";
    private static volatile DualAppsManager sInstance = null;
    private INtDualAppsManager mImpl = (INtDualAppsManager) NtExtFactory.getOrCreate(INtExtFactory.ExtType.NT_DUAL_APPS_MANAGER);

    private DualAppsManager() {
    }

    public static DualAppsManager get() {
        if (sInstance == null) {
            synchronized (DualAppsManager.class) {
                if (sInstance == null) {
                    DualAppsManager instance = new DualAppsManager();
                    if (instance.mImpl != null) {
                        instance.mImpl.onInit();
                    }
                    sInstance = instance;
                }
            }
        }
        return sInstance;
    }

    public static boolean isDualAppsUserId(int userId) {
        return ((INtDualAppsManager) NtExtFactory.getOrCreate(INtExtFactory.ExtType.NT_DUAL_APPS_MANAGER)).isDualAppsUserId(userId);
    }

    public static int getDualAppsUserId() {
        return ((INtDualAppsManager) NtExtFactory.getOrCreate(INtExtFactory.ExtType.NT_DUAL_APPS_MANAGER)).getDualAppsUserId();
    }

    public static int getOwnerOrCloneUserId(int userId) {
        return ((INtDualAppsManager) NtExtFactory.getOrCreate(INtExtFactory.ExtType.NT_DUAL_APPS_MANAGER)).getOwnerOrCloneUserId(userId);
    }

    public static String getActionDualSpaceCreated() {
        return ((INtDualAppsManager) NtExtFactory.getOrCreate(INtExtFactory.ExtType.NT_DUAL_APPS_MANAGER)).getActionDualSpaceCreated();
    }

    public boolean isDualSpaceExists() {
        return this.mImpl.isDualSpaceExists();
    }

    public boolean isDualSpaceInitialized() {
        return this.mImpl.isDualSpaceInitialized();
    }

    public void prepareDualSpace(DualSpaceCreationCallback callback) {
        this.mImpl.prepareDualSpace(callback);
    }

    public void clearDualSpace(DualSpaceDeletionCallback callback) {
        this.mImpl.clearDualSpace(callback);
    }

    public int installApp(String packageName, int uid) {
        return this.mImpl.installApp(packageName, uid);
    }

    public void uninstallApp(String packageName, int uid, DualAppDeletionCallback callback) {
        this.mImpl.uninstallApp(packageName, uid, callback);
    }

    public List<ResolveInfo> queryRecommendedAppList(Intent intent, int flags) {
        return this.mImpl.queryRecommendedAppList(intent, flags);
    }

    public List<ResolveInfo> queryAvailableAppList(Intent intent, int flags) {
        return this.mImpl.queryAvailableAppList(intent, flags);
    }

    public List<String> queryAllowPackages() {
        return this.mImpl.queryAllowPackages();
    }

    public List<String> queryHiddenPackages() {
        return this.mImpl.queryHiddenPackages();
    }

    public static abstract class DualSpaceCreationCallback {
        public void onPrepareDone() {
        }

        public void onFailure(int errorCode) {
        }
    }

    public static abstract class DualSpaceDeletionCallback {
        public void onDeleteDone() {
        }

        public void onFailure() {
        }
    }

    public static abstract class DualAppDeletionCallback {
        public void onAppDeleted(String packageName, int code) {
        }
    }
}
