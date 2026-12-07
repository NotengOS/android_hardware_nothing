package com.nothing.kafka;

import android.content.ContentResolver;
import android.content.Context;
import android.database.ContentObserver;
import android.database.Cursor;
import android.net.Uri;
import android.os.Handler;
import android.os.UserHandle;
import android.util.Log;

/* JADX INFO: loaded from: classes4.dex */
public class EventObserver extends ContentObserver {
    private static final String TAG = "EventObserver";
    private EventCallback mCallback;
    private Context mContext;
    private boolean mNeedUpdate;
    private ContentResolver mResolver;
    private Uri mUri;

    public interface EventCallback {
        void updateEvent(String str);
    }

    public EventObserver(Context context, Handler handler, String eventTag) {
        super(handler);
        this.mResolver = null;
        this.mCallback = null;
        this.mUri = null;
        this.mNeedUpdate = false;
        this.mContext = null;
        this.mContext = context;
        this.mResolver = context.getContentResolver();
        this.mUri = Uri.parse("content://" + EventProducer.AUTHORITY + "/" + eventTag);
    }

    public void register(EventCallback callback, boolean needUpdate) {
        this.mNeedUpdate = needUpdate;
        this.mCallback = callback;
        this.mResolver.registerContentObserver(this.mUri, false, this);
    }

    public void register(EventCallback callback, boolean needUpdate, UserHandle userHandle) {
        this.mNeedUpdate = needUpdate;
        this.mCallback = callback;
        try {
            this.mResolver = this.mContext.createPackageContextAsUser(this.mContext.getPackageName(), 0, userHandle).getContentResolver();
        } catch (Exception e) {
            Log.e(TAG, e.getMessage());
        }
        this.mResolver.registerContentObserverAsUser(this.mUri, false, this, userHandle);
    }

    public void unregister() {
        this.mResolver.unregisterContentObserver(this);
    }

    @Override // android.database.ContentObserver
    public void onChange(boolean selfChange) {
        if (this.mCallback == null) {
            Log.e(TAG, "Callback is null");
            return;
        }
        boolean z = this.mNeedUpdate;
        EventCallback eventCallback = this.mCallback;
        if (z) {
            eventCallback.updateEvent(getEventValue());
        } else {
            eventCallback.updateEvent(null);
        }
    }

    private String getEventValue() {
        String result = null;
        Cursor cursor = null;
        try {
            try {
                cursor = this.mResolver.query(this.mUri, null, null, null, null);
                if (cursor != null && cursor.moveToFirst()) {
                    result = cursor.getString(cursor.getColumnIndex("result"));
                }
            } catch (Exception e) {
                Log.d(TAG, e.getMessage());
            }
            return result;
        } finally {
            if (cursor != null) {
                cursor.close();
            }
        }
    }
}
