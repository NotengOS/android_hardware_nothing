package com.nothing.experience;

import android.content.Context;
import android.os.Bundle;

public class AppTracking {
    public static AppTracking instance;
    private AppTracking(Context context) {}

    public static AppTracking getInstance(Context context) {
        if (instance == null) {
            synchronized (AppTracking.class) {
                if (instance == null) {
                    instance = new AppTracking(context);
                }
            }
        }
        return instance;
    }

    public boolean logProductEvent(String str, Bundle bundle) {
        return false;
    }

    public boolean logActivationEvent(String str, Bundle bundle) {
        return false;
    }

    public boolean logQualityEvent(String str, Bundle bundle) {
        return false;
    }
}
