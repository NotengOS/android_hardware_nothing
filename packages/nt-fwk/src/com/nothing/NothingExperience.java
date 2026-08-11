package com.nothing.experience.sdk;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;

public class NothingExperience {
    public static NothingExperience instance;
    private Context mContext;

    private NothingExperience(Context context) {
        this.mContext = context;
    }

    public static NothingExperience getInstance(Context context) {
        if (instance == null) {
            synchronized (NothingExperience.class) {
                if (instance == null) {
                    instance = new NothingExperience(context);
                }
            }
        }
        return instance;
    }

    public boolean logEvent(String str, Bundle bundle) {
        return false;
    }

    public boolean logActivationEvent(String str, Bundle bundle) {
        return false;
    }

    public boolean logQualityEvent(String str, Bundle bundle) {
        return false;
    }
}
