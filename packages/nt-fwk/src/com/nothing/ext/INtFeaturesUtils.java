package com.nothing.ext;

/* JADX INFO: loaded from: classes4.dex */
public interface INtFeaturesUtils {
    public static final INtFeaturesUtils DEFAULT = new INtFeaturesUtils() { // from class: com.nothing.ext.INtFeaturesUtils.1
    };

    default boolean isSupport(int... features) {
        return false;
    }
}
