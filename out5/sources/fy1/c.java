package fy1;

import java.util.HashMap;
import java.util.HashSet;
import java.util.concurrent.atomic.AtomicBoolean;
import mtopsdk.common.util.TBSdkLog;
import org.android.agoo.common.AgooConstants;
import zx1.e;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class c {
    public static volatile e a;
    public static volatile AtomicBoolean b = new AtomicBoolean(false);

    public static void a(String str, String str2, String str3) {
        if (a == null) {
            return;
        }
        if (b.compareAndSet(false, true)) {
            HashSet hashSet = new HashSet();
            hashSet.add("type");
            hashSet.add("errorcode");
            hashSet.add(AgooConstants.MESSAGE_FLAG);
            if (a != null) {
                a.b("mtopsdk", "signException", hashSet, null);
            }
        }
        HashMap mapA = android.taobao.windvane.jsbridge.c.a("type", str, "errorcode", str2);
        mapA.put(AgooConstants.MESSAGE_FLAG, str3);
        if (a != null) {
            a.a("mtopsdk", "signException", mapA, null);
        }
    }

    public static void b(e eVar) {
        a = eVar;
        TBSdkLog.g("mtopsdk.SignStatistics", null, "set IUploadStats =" + eVar);
    }
}
