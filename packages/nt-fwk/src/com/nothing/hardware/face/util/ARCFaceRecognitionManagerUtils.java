package com.nothing.hardware.face.util;

import android.util.Slog;

/* JADX INFO: loaded from: classes4.dex */
public class ARCFaceRecognitionManagerUtils {
    private static String TAG = "ARCFaceRecognitionManagerUtils";

    public static int toFrameworkVendorCode(int vendorCode) {
        int resultCode = -1;
        switch (vendorCode) {
            case 28673:
                resultCode = 0;
                break;
        }
        Slog.d(TAG, " toFrameworkVendorCode:" + vendorCode + " to:" + resultCode);
        return resultCode;
    }
}
