package com.taobao.android.ultron.utils;

import android.content.Context;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class DebugUtils {
    static Boolean sDebuggable;

    public static boolean isDebuggable(Context context) {
        if (sDebuggable == null) {
            boolean z12 = false;
            try {
                if ((context.getApplicationInfo().flags & 2) != 0) {
                    z12 = true;
                }
            } catch (Exception unused) {
            }
            sDebuggable = Boolean.valueOf(z12);
        }
        return sDebuggable.booleanValue();
    }
}
