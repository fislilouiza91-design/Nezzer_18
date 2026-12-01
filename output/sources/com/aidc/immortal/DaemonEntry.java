package com.aidc.immortal;

import android.annotation.SuppressLint;
import androidx.annotation.Keep;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class DaemonEntry {
    @Keep
    @SuppressLint({"NewApi"})
    public static void main(String[] strArr) {
        try {
            e.a(DaemonParams.parse(strArr[0]));
        } catch (Exception e12) {
            KLog.d("DaemonEntry", "main", e12, new Object[0]);
        }
    }
}
