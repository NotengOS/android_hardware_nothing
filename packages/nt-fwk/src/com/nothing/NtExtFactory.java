package com.nothing;

import android.os.Build;
import android.util.Slog;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Function;

/* JADX INFO: loaded from: classes4.dex */
public class NtExtFactory {
    private static final String FACTORY_IMPL_CLASS = "com.nothing.NtExtFactoryImpl";
    private static final String TAG = "NtExtFactory";
    private static volatile INtExtFactory sNtExtFactory = null;

    private NtExtFactory() {
    }

    public static INtExtFactory getInstance() {
        INtExtFactory factory = sNtExtFactory;
        if (factory == null) {
            init();
            factory = sNtExtFactory;
        }
        return factory;
    }

    public static Object getOrCreate(INtExtFactory.ExtType type) {
        return getInstance().getOrCreate(type);
    }

    public static Object create(INtExtFactory.ExtType type) {
        return getInstance().create(type);
    }

    public static final void init() {
        synchronized (NtExtFactory.class) {
            if (sNtExtFactory != null) {
                return;
            }
            try {
                sNtExtFactory = (INtExtFactory) Class.forName(FACTORY_IMPL_CLASS).newInstance();
            } catch (Exception ex) {
                Slog.e(TAG, "init failed", ex);
            }
            if (sNtExtFactory == null) {
                Slog.d(TAG, "using default factory");
                sNtExtFactory = new DefaultFactoryImpl();
            }
        }
    }

    public static class DefaultFactoryImpl implements INtExtFactory {
        protected ConcurrentHashMap<INtExtFactory.ExtType, Object> mCache = new ConcurrentHashMap<>(128);

        @Override // com.nothing.INtExtFactory
        public Object getOrCreate(INtExtFactory.ExtType type) {
            return this.mCache.computeIfAbsent(type, new Function<INtExtFactory.ExtType, Object>() { // from class: com.nothing.NtExtFactory$DefaultFactoryImpl$$ExternalSyntheticLambda0
                @Override // java.util.function.Function
                public final Object apply(INtExtFactory.ExtType obj) {
                    return DefaultFactoryImpl.this.create(obj);
                }
            });
        }

        @Override // com.nothing.INtExtFactory
        public Object create(INtExtFactory.ExtType type) {
            if (Build.IS_DEBUGGABLE) {
                Slog.d(getTag(), "create[default]: type= " + type);
            }
            return type.get();
        }

        protected String getTag() {
            return getClass().getSimpleName();
        }
    }
}
