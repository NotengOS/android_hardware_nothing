package com.nothing.ext;

/* JADX INFO: loaded from: classes4.dex */
public interface INtUtils {
    public static final INtUtils DEFAULT = new INtUtils() { // from class: com.nothing.ext.INtUtils.1
    };

    default boolean isSupportNdot(String locale) {
        return false;
    }

    default boolean isSupportNType(String locale) {
        return false;
    }

    default boolean isNdotEnable() {
        return false;
    }

    default boolean isNotoSerif(String locale) {
        return false;
    }

    default byte[] encrypt(byte[] plaintext, String key) throws Exception {
        return new byte[0];
    }

    default byte[] decrypt(byte[] cipherText, String key) {
        return new byte[0];
    }

    default String getDefaultKey(String key) {
        return "";
    }

    default boolean isDevice(String device) {
        return false;
    }

    default boolean isPlatformQCOM() {
        return false;
    }

    default boolean isPlatformMTK() {
        return false;
    }
}
