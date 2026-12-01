package uh;

import com.alibaba.mtl.appmonitor.AppMonitor;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class c {
    public static void a(String str, String str2, Object... objArr) {
        AppMonitor.Alarm.commitFail("PrefetchX", "PrefetchX_JSModule", d.c(objArr), str, str2);
    }
}
