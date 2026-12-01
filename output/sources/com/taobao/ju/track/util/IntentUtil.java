package com.taobao.ju.track.util;

import android.content.Intent;
import com.taobao.ju.track.impl.TrackImpl;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public class IntentUtil {
    public static String getComponentSimpleClassName(Intent intent) {
        if (intent == null) {
            return null;
        }
        String className = intent.getComponent().getClassName();
        return className.substring(Math.max(0, className.lastIndexOf(TrackImpl.PARAM_INTERNAL_SPM_SPLIT) + 1));
    }
}
