package ox1;

import com.braintreepayments.api.c3;
import java.util.concurrent.ConcurrentHashMap;
import mtopsdk.common.util.TBSdkLog;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class b {
    public static final ConcurrentHashMap<String, c> a = new ConcurrentHashMap<>();

    /* JADX WARN: Code duplicated, block: B:18:0x0051  */
    public static void a(long j, long j2, String str) {
        long j3;
        if (c3.c(str)) {
            return;
        }
        c cVar = a.get(str);
        if (j2 > 0) {
            j3 = j2 / 1000;
        } else {
            tx1.c cVar2 = tx1.c.q;
            if (c3.c(str)) {
                j3 = 0;
            } else {
                String str2 = (String) tx1.c.u.get(str);
                if (c3.c(str2)) {
                    j3 = 0;
                } else {
                    try {
                        j3 = Long.parseLong(str2);
                    } catch (Exception e) {
                        StringBuilder sbA = androidx.appcompat.view.a.a("[getIndividualApiLockInterval]parse individual apiLock interval error.apiKey=", str, " ---");
                        sbA.append(e.toString());
                        TBSdkLog.d("mtopsdk.SwitchConfig", null, sbA.toString());
                        j3 = 0;
                    }
                }
            }
        }
        if (j3 <= 0) {
            j3 = tx1.c.r.k;
            if (j3 <= 0) {
                j3 = 10;
            }
        }
        if (cVar == null) {
            cVar = new c();
            cVar.a = str;
            cVar.b = j;
            cVar.c = j3;
        } else {
            cVar.b = j;
            cVar.c = j3;
        }
        a.put(str, cVar);
        if (TBSdkLog.h(TBSdkLog.LogEnable.WarnEnable)) {
            StringBuilder sb = new StringBuilder("[lock]");
            StringBuilder sb2 = new StringBuilder(32);
            sb2.append(", currentTime=");
            sb2.append(j);
            sb2.append(", lockEntity=");
            sb2.append(cVar.toString());
            sb.append((Object) sb2);
            TBSdkLog.i("mtopsdk.ApiLockHelper", null, sb.toString());
        }
    }
}
