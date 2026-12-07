package com.nothing.utils;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import com.nothing.INtExtFactory;
import com.nothing.NtExtFactory;
import com.nothing.ext.INtIconFactory;
import com.nothing.ext.INtUtils;

/* JADX INFO: loaded from: classes4.dex */
public class Utils {
    private static final String TAG = "NtUtils";

    public static boolean isSupportNdot(String locale) {
        return ((INtUtils) NtExtFactory.getOrCreate(INtExtFactory.ExtType.NT_UTILS)).isSupportNdot(locale);
    }

    public static boolean isSupportNType(String locale) {
        return ((INtUtils) NtExtFactory.getOrCreate(INtExtFactory.ExtType.NT_UTILS)).isSupportNType(locale);
    }

    public static boolean isNdotEnable() {
        return ((INtUtils) NtExtFactory.getOrCreate(INtExtFactory.ExtType.NT_UTILS)).isNdotEnable();
    }

    public static boolean isNotoSerif(String locale) {
        return ((INtUtils) NtExtFactory.getOrCreate(INtExtFactory.ExtType.NT_UTILS)).isNotoSerif(locale);
    }

    public static byte[] encrypt(byte[] plaintext, String key) throws Exception {
        return ((INtUtils) NtExtFactory.getOrCreate(INtExtFactory.ExtType.NT_UTILS)).encrypt(plaintext, key);
    }

    public static byte[] decrypt(byte[] cipherText, String key) {
        return ((INtUtils) NtExtFactory.getOrCreate(INtExtFactory.ExtType.NT_UTILS)).decrypt(cipherText, key);
    }

    public static String getDefaultKey(String key) {
        return ((INtUtils) NtExtFactory.getOrCreate(INtExtFactory.ExtType.NT_UTILS)).getDefaultKey(key);
    }

    public static Drawable createNormalizedIcon(Context context, Drawable icon) {
        return ((INtIconFactory) NtExtFactory.getOrCreate(INtExtFactory.ExtType.NT_ICON)).createNormalizedIcon(context, icon);
    }

    public static Bitmap drawableToBitmap(Drawable drawable) {
        Bitmap bitmap;
        if (drawable instanceof BitmapDrawable) {
            BitmapDrawable bitmapDrawable = (BitmapDrawable) drawable;
            if (bitmapDrawable.getBitmap() != null) {
                return bitmapDrawable.getBitmap();
            }
        }
        if (drawable.getIntrinsicWidth() <= 0 || drawable.getIntrinsicHeight() <= 0) {
            bitmap = Bitmap.createBitmap(1, 1, Bitmap.Config.ARGB_8888);
        } else {
            bitmap = Bitmap.createBitmap(drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight(), Bitmap.Config.ARGB_8888);
        }
        Canvas canvas = new Canvas(bitmap);
        drawable.setBounds(0, 0, canvas.getWidth(), canvas.getHeight());
        drawable.draw(canvas);
        return bitmap;
    }
}
