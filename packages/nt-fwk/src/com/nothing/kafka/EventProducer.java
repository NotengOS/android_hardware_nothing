package com.nothing.kafka;

import android.content.ContentResolver;
import android.content.Context;
import com.nothing.INtExtFactory;
import com.nothing.NtExtFactory;
import com.nothing.ext.INtKafka;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* JADX INFO: loaded from: classes4.dex */
public class EventProducer {
    private static final String TAG = "EventProducer";
    private ContentResolver mResolver;
    ExecutorService singleThreadPool = Executors.newSingleThreadExecutor();
    public static final String AUTHORITY = ((INtKafka) NtExtFactory.getOrCreate(INtExtFactory.ExtType.NT_KAFKA)).getAuthority();
    private static EventProducer mInstance = null;

    public static synchronized EventProducer getInstance(Context context) {
        if (mInstance == null) {
            mInstance = new EventProducer(context);
        }
        return mInstance;
    }

    private EventProducer(Context context) {
        this.mResolver = null;
        this.mResolver = context.getContentResolver();
    }

    public void fire(final String eventTag, final String eventValue) {
        this.singleThreadPool.execute(new Runnable() { // from class: com.nothing.kafka.EventProducer$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                EventProducer.this.lambda$fire$0(eventTag, eventValue);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: fireInner, reason: merged with bridge method [inline-methods] */
    public void lambda$fire$0(String eventTag, String eventValue) {
        ((INtKafka) NtExtFactory.getOrCreate(INtExtFactory.ExtType.NT_KAFKA)).fire(this.mResolver, eventTag, eventValue);
    }
}
