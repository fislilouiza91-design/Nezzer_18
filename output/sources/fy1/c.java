package fy1;

import java.util.HashMap;
import java.util.HashSet;
import java.util.concurrent.atomic.AtomicBoolean;
import mtopsdk.common.util.TBSdkLog;
import zx1.e;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static volatile e f53195a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static volatile AtomicBoolean f53196b = new AtomicBoolean(false);

    public static void a(String str, String str2, String str3) {
        if (f53195a == null) {
            return;
        }
        if (f53196b.compareAndSet(false, true)) {
            HashSet hashSet = new HashSet();
            hashSet.add("type");
            hashSet.add("errorcode");
            hashSet.add("flag");
            if (f53195a != null) {
                f53195a.b("mtopsdk", "signException", hashSet, null);
            }
        }
        HashMap mapA = android.taobao.windvane.jsbridge.c.a("type", str, "errorcode", str2);
        mapA.put("flag", str3);
        if (f53195a != null) {
            f53195a.a("mtopsdk", "signException", mapA, null);
        }
    }

    public static void b(e eVar) {
        f53195a = eVar;
        TBSdkLog.g("mtopsdk.SignStatistics", null, "set IUploadStats =" + eVar);
    }
}
