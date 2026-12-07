package com.nothing;

import com.nothing.ext.INtUsDexoptManager;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class NtUserDexoptManager {
    private static final String TAG = "NtUserDexoptManager";

    public interface BatchDexOptimizationCallback {
        void onCompleted();

        void onConnected(List<String> list, int i, String str);

        void onError(String str);

        void onProgress(int i, int i2, String str);
    }

    public static boolean connect(BatchDexOptimizationCallback callback) {
        if (callback == null) {
            return false;
        }
        return ((INtUsDexoptManager) NtExtFactory.getOrCreate(INtExtFactory.ExtType.NT_US_DEXOPT_MANAGER)).connect(callback);
    }

    public static void disconnect() {
        ((INtUsDexoptManager) NtExtFactory.getOrCreate(INtExtFactory.ExtType.NT_US_DEXOPT_MANAGER)).disconnect();
    }

    public static List<String> getPkgsToBeOptimized() {
        return ((INtUsDexoptManager) NtExtFactory.getOrCreate(INtExtFactory.ExtType.NT_US_DEXOPT_MANAGER)).getPkgsToBeOptimizedForUser();
    }

    public static void performDexOptimization() {
        ((INtUsDexoptManager) NtExtFactory.getOrCreate(INtExtFactory.ExtType.NT_US_DEXOPT_MANAGER)).performDexOptimizationForUser();
    }
}
