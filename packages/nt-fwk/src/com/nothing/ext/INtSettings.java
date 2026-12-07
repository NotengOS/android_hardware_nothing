package com.nothing.ext;

import android.net.Uri;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
public interface INtSettings {
    public static final INtSettings DEFAULT = new INtSettings() { // from class: com.nothing.ext.INtSettings.1
    };

    default void addCloneToManagedProfileForSecure(Set<String> settings) {
    }

    default int resolveOwningUserIdForSecureSetting(int userId, String setting) {
        return -10000;
    }

    default int resolveOwningUserIdForSystemSetting(int userId, String setting) {
        return -10000;
    }

    default String[] appendNtBackupWhitelist(String[] backupWhitelist, Uri contentUri) {
        return null;
    }

    default boolean isNtValidSettingValue(String key, String value, Uri contentUri) {
        return false;
    }

    default Map<String, String> getNtBackupValidators(Uri contentUri) {
        return null;
    }

    default boolean isNtSettingBooleanValidator(String value) {
        return false;
    }

    default boolean isNtSettingIntegerValidator(String value) {
        return false;
    }

    default boolean isNtSettingStringValidator(String value) {
        return false;
    }

    default boolean shouldNotifyToDual(int userId, String setting) {
        return false;
    }
}
