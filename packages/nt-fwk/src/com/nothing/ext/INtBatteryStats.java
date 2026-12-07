package com.nothing.ext;

import java.io.PrintWriter;

/* JADX INFO: loaded from: classes4.dex */
public interface INtBatteryStats {
    public static final int CELLULAR_4G = 64;
    public static final int CELLULAR_5G = 128;
    public static final int CELLULAR_OTHER = 192;
    public static final int CELLULAR_OUT_OF_SERVICE = 0;
    public static final long CURRENT_MODE_MASK = -4294967296L;
    public static final int CURRENT_MODE_SHIFT = 32;
    public static final INtBatteryStats DEFAULT = new INtBatteryStats() { // from class: com.nothing.ext.INtBatteryStats.1
    };
    public static final long MODIFIED_MODE_MASK = 4294967295L;
    public static final int NETWORK_CELLULAR = 32;
    public static final int NETWORK_NONE = 0;
    public static final int NETWORK_OTHER = 48;
    public static final int NETWORK_WIFI = 16;
    public static final int STEP_LEVEL_MODE_CELLULAR_STATE = 192;
    public static final int STEP_LEVEL_MODE_NETWORK_STATE = 48;

    default void encodeEntryInit(int initMode, StringBuilder out) {
    }

    default void encodeEntryMod(int modMode, StringBuilder out) {
    }

    default long decodeEntry(char value) {
        return 0L;
    }

    default int updateConnectivityModeMod(int type, int modified, int current) {
        return 0;
    }

    default int updateConnectivityModeCur(int type, int current) {
        return 0;
    }

    default int updatePhoneDataStateMod(int bin, int modified, int current) {
        return 0;
    }

    default int updatePhoneDataStateCur(int bin, int current) {
        return 0;
    }

    default boolean dumpInfo(boolean hasMode, long initMode, long modMode, PrintWriter pw) {
        return false;
    }
}
