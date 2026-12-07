package com.nothing.ext;

import com.nothing.NtUserDexoptManager;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public interface INtUsDexoptManager {
    public static final INtUsDexoptManager DEFAULT = new INtUsDexoptManager() { // from class: com.nothing.ext.INtUsDexoptManager.1
    };

    default boolean connect(NtUserDexoptManager.BatchDexOptimizationCallback callback) {
        return false;
    }

    default void disconnect() {
    }

    default List<String> getPkgsToBeOptimizedForUser() {
        return Collections.emptyList();
    }

    default void performDexOptimizationForUser() {
    }
}
