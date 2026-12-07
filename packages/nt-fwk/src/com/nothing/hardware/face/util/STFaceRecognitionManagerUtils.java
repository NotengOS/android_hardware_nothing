package com.nothing.hardware.face.util;

import android.util.Slog;

/* JADX INFO: loaded from: classes4.dex */
public class STFaceRecognitionManagerUtils {
    private static String TAG = "STFaceRecognitionManagerUtils";

    public static int toFrameworkVendorCode(int vendorCode) {
        int resultCode = -1;
        switch (vendorCode) {
            case 129:
                resultCode = 0;
                break;
        }
        Slog.d(TAG, " toFrameworkVendorCode:" + vendorCode + " to:" + resultCode);
        return resultCode;
    }
}
