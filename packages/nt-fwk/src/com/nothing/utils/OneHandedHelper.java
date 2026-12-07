package com.nothing.utils;

import android.content.Context;
import android.database.ContentObserver;
import android.os.Handler;
import android.os.SystemProperties;
import android.provider.Settings;
import android.util.DisplayMetrics;
import android.util.Slog;
import android.view.WindowManager;

/* JADX INFO: loaded from: classes4.dex */
public class OneHandedHelper {
    private static final float OFFSET_PERCENTAGE_CONFIG = 0.4f;
    private static final String ONE_HANDED_MODE_OFFSET_PERCENTAGE = "persist.debug.one_handed_offset_percentage";
    private static final String ONE_HANDED_STATE = "one_handed_state";
    private static final int STATE_ACTIVE = 2;
    private static final int STATE_ENTERING = 1;
    private static final int STATE_EXITING = 3;
    private static final int STATE_NONE = 0;
    private static final String TAG = "OneHandedHelper";
    private Context mContext;
    private float mOneHandedOffSetFraction;
    private int mState;
    private WindowManager mWindowManager;
    private static OneHandedHelper sInstance = null;
    private static OnChangeListener mListener = null;
    private Handler mHandler = new Handler();
    private ContentObserver mOneHandedStateObserver = new ContentObserver(this.mHandler) { // from class: com.nothing.utils.OneHandedHelper.1
        @Override // android.database.ContentObserver
        public void onChange(boolean selfChange) {
            OneHandedHelper.this.mState = Settings.Secure.getIntForUser(OneHandedHelper.this.mContext.getContentResolver(), OneHandedHelper.ONE_HANDED_STATE, 0, -2);
            Slog.d(OneHandedHelper.TAG, "one handed state = " + OneHandedHelper.this.mState);
            if (OneHandedHelper.mListener != null) {
                OneHandedHelper.mListener.onChange(OneHandedHelper.this.mState);
            }
        }
    };

    public interface OnChangeListener {
        void onChange(int i);
    }

    public static OneHandedHelper getInstance(Context context, OnChangeListener listener) {
        if (listener != null) {
            mListener = listener;
        }
        return getInstance(context);
    }

    public static OneHandedHelper getInstance(Context context) {
        if (sInstance == null) {
            sInstance = new OneHandedHelper(context);
        }
        return sInstance;
    }

    private OneHandedHelper(Context context) {
        this.mContext = context;
        this.mContext.getContentResolver().registerContentObserver(Settings.Secure.getUriFor(ONE_HANDED_STATE), false, this.mOneHandedStateObserver);
        this.mOneHandedStateObserver.onChange(true);
        this.mWindowManager = (WindowManager) context.getSystemService(WindowManager.class);
        int sysPropPercentageConfig = SystemProperties.getInt(ONE_HANDED_MODE_OFFSET_PERCENTAGE, Math.round(40.0f));
        this.mOneHandedOffSetFraction = sysPropPercentageConfig / 100.0f;
    }

    public boolean isOneHandedModeActive() {
        return this.mState == 1 || this.mState == 2;
    }

    public boolean isOneHandedModeAnimationRunning() {
        return this.mState == 1 || this.mState == 3;
    }

    public int getOneHandedOffSet() {
        if (isOneHandedModeActive()) {
            DisplayMetrics metrics = new DisplayMetrics();
            this.mWindowManager.getDefaultDisplay().getRealMetrics(metrics);
            return Math.round(metrics.heightPixels * this.mOneHandedOffSetFraction);
        }
        return 0;
    }
}
