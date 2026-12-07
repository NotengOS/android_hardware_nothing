package com.nothing.ext;

import android.content.ContentResolver;

/* JADX INFO: loaded from: classes4.dex */
public interface INtKafka {
    public static final INtKafka DEFAULT = new INtKafka() { // from class: com.nothing.ext.INtKafka.1
    };

    default String getAuthority() {
        return "";
    }

    default void fire(ContentResolver resolver, String eventTag, String eventValue) {
    }
}
