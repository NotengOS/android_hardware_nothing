package com.nothing.ext;

import android.content.Context;
import android.graphics.drawable.Drawable;

/* JADX INFO: loaded from: classes4.dex */
public interface INtIconFactory {
    public static final INtIconFactory DEFAULT = new INtIconFactory() { // from class: com.nothing.ext.INtIconFactory.1
    };

    default Drawable createNormalizedIcon(Context context, Drawable icon) {
        return null;
    }
}
