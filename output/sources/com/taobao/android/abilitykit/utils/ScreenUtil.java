package com.taobao.android.abilitykit.utils;

import android.content.Context;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class ScreenUtil {
    private ScreenUtil() {
    }

    public static int dip2px(@NonNull Context context, float f12) {
        return Math.round(f12 * context.getResources().getDisplayMetrics().density);
    }
}
