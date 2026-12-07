package com.nothing.utils;

import android.content.Context;
import com.nothing.INtExtFactory;
import com.nothing.NtExtFactory;
import com.nothing.ext.INtTrackingUtils;

/* JADX INFO: loaded from: classes4.dex */
public class NtTrackingUtils {
    private static final String TAG = "NtTrackingUtils";
    private static NtTrackingUtils mInstance = null;
    private Context mContext;

    public static synchronized NtTrackingUtils getInstance(Context context) {
        if (mInstance == null) {
            mInstance = new NtTrackingUtils(context);
        }
        return mInstance;
    }

    private NtTrackingUtils(Context context) {
        this.mContext = null;
        this.mContext = context;
    }

    public void init() {
        ((INtTrackingUtils) NtExtFactory.getOrCreate(INtExtFactory.ExtType.NT_TRACKING_UTILS)).init(this.mContext);
    }

    public void recordAppInstall(String packageName, String source) {
        ((INtTrackingUtils) NtExtFactory.getOrCreate(INtExtFactory.ExtType.NT_TRACKING_UTILS)).recordAppInstall(this.mContext, packageName, source);
    }

    public void recordAppUnInstall(String packageName, String source) {
        ((INtTrackingUtils) NtExtFactory.getOrCreate(INtExtFactory.ExtType.NT_TRACKING_UTILS)).recordAppUnInstall(packageName, source);
    }

    public void recordOtaSendNotificationEvent(String key) {
        ((INtTrackingUtils) NtExtFactory.getOrCreate(INtExtFactory.ExtType.NT_TRACKING_UTILS)).recordOtaSendNotificationEvent(key);
    }

    public void recordOtaNotificationLaunchEvent(String key) {
        ((INtTrackingUtils) NtExtFactory.getOrCreate(INtExtFactory.ExtType.NT_TRACKING_UTILS)).recordOtaNotificationLaunchEvent(key);
    }

    public void recordInstallError(String pkg, int error) {
        ((INtTrackingUtils) NtExtFactory.getOrCreate(INtExtFactory.ExtType.NT_TRACKING_UTILS)).recordInstallError(pkg, error);
    }
}
