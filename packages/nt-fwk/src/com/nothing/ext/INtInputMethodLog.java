package com.nothing.ext;

import android.content.Context;
import com.android.internal.protolog.common.IProtoLog;
import java.io.PrintWriter;

/* JADX INFO: loaded from: classes4.dex */
public interface INtInputMethodLog {
    public static final INtInputMethodLog DEFAULT = new INtInputMethodLog() { // from class: com.nothing.ext.INtInputMethodLog.1
    };

    default boolean dumpIMMS(PrintWriter pw, String[] args, IProtoLog protoLog, Context context) {
        return false;
    }

    default void updateDebugToClass() {
    }
}
