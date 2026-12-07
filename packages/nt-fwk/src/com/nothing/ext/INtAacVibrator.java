package com.nothing.ext;

import android.content.Context;
import android.media.MediaPlayer;
import android.media.Ringtone;
import android.net.Uri;
import android.os.Parcel;
import android.os.VibrationEffect;

/* JADX INFO: loaded from: classes4.dex */
public interface INtAacVibrator {
    public static final INtAacVibrator DEFAULT = new INtAacVibrator() { // from class: com.nothing.ext.INtAacVibrator.1
    };

    public interface AudioTrackStatusChangedCallback {
    }

    default boolean isExtendedEffect(int token) {
        return false;
    }

    default VibrationEffect createExtendedEffect(Parcel in) {
        return null;
    }

    default void playPattern(String path, int loop) {
    }

    default void checkDoAlarmVibrate(Uri uri) {
    }

    default boolean isAlarmRingtone(Uri uri) {
        return false;
    }

    default boolean isNeedPlayIfMute(Ringtone ringtone) {
        return false;
    }

    default boolean isInternalVibrateRingtone(Ringtone ringtone) {
        return false;
    }

    default boolean isGenerateRingtone(Uri uri) {
        return false;
    }

    default void checkStopRingtoneVibrate(Ringtone ringtone, AudioTrackStatusChangedCallback callback) {
    }

    default void unregisterAudioTrackStatusChangedCallback(AudioTrackStatusChangedCallback callback) {
    }

    default void init(Context context) {
    }

    default void checkStartRingtoneVibrate(Ringtone ringtone, Uri uri, int status, int uid, int pid, int streamType, String pkgName, int sessionId) {
    }

    default void stopPlayRingtoneVibrate(MediaPlayer mediaPlayer, Ringtone ringtone, boolean forcestop) {
    }

    default void playNotificationRingtoneVibrate(MediaPlayer mediaPlayer, Ringtone ringtone, Uri uri) {
    }

    default void registerAudioTrackStatusChangedCallback(AudioTrackStatusChangedCallback callback) {
    }

    default void onAudioTrackStatusChanged(Ringtone ringtone, Uri uri, int status, int uid, int pid, int streamType, String pkgName, int sessionId, AudioTrackStatusChangedCallback callback) {
    }
}
