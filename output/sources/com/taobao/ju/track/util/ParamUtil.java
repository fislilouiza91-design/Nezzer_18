package com.taobao.ju.track.util;

import android.content.Intent;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public class ParamUtil {
    public static String getStringExtra(Intent intent, String str) {
        if (intent != null) {
            try {
                return intent.getStringExtra(str);
            } catch (Exception e12) {
                e12.printStackTrace();
            }
        }
        return "";
    }

    public static boolean hasExtra(Intent intent, String str) {
        if (intent != null) {
            try {
                if (intent.hasExtra(str)) {
                    return true;
                }
            } catch (Exception e12) {
                e12.printStackTrace();
            }
        }
        return false;
    }
}
