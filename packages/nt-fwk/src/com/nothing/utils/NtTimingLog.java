package com.nothing.utils;

import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import android.util.Slog;
import java.util.function.Supplier;

/* JADX INFO: loaded from: classes4.dex */
public class NtTimingLog implements AutoCloseable {
    private boolean mDebugEnabled;
    private final int mLogId;
    private String mMessage;
    private final long mStartTime;
    private Supplier<String> mSupplier;
    private final String mTag;

    private NtTimingLog(int logId, String tag) {
        this.mDebugEnabled = true;
        this.mStartTime = SystemClock.uptimeMillis();
        this.mLogId = logId;
        this.mTag = tag;
    }

    private NtTimingLog(int logId, String tag, boolean debugEnabled) {
        this(logId, tag);
        this.mDebugEnabled = debugEnabled;
    }

    public NtTimingLog(int logId, String tag, boolean debugEnabled, String message) {
        this(logId, tag, debugEnabled);
        this.mMessage = message;
    }

    public NtTimingLog(int logId, String tag, boolean debugEnabled, String messageStart, String messageEnd) {
        this(logId, tag, debugEnabled, messageEnd);
        printLog(messageStart);
    }

    public NtTimingLog(int logId, String tag, boolean debugEnabled, Supplier<String> supplier) {
        this(logId, tag, debugEnabled);
        this.mSupplier = supplier;
    }

    @Override // java.lang.AutoCloseable
    public void close() {
        if (!this.mDebugEnabled) {
            return;
        }
        StringBuilder sb = new StringBuilder();
        if (this.mSupplier != null) {
            sb.append(this.mSupplier.get());
        } else if (!TextUtils.isEmpty(this.mMessage)) {
            sb.append(this.mMessage);
        }
        sb.append(" in " + (SystemClock.uptimeMillis() - this.mStartTime) + " ms");
        printLog(sb.toString());
    }

    private void printLog(String message) {
        if (!this.mDebugEnabled) {
            return;
        }
        int i = this.mLogId;
        String str = this.mTag;
        if (i == 3) {
            Slog.i(str, message);
        } else {
            Log.i(str, message);
        }
    }
}
