package com.taobao.android.protodb;

import android.app.Application;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class DaemonTask {
    public static void init(Application application, HashMap<String, Object> map) {
        try {
            LSDB.compactAll();
        } catch (Throwable unused) {
        }
    }
}
