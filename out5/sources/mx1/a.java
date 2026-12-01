package mx1;

import com.braintreepayments.api.c3;
import java.util.LinkedList;
import mtopsdk.common.util.TBSdkLog;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public abstract class a {
    public final LinkedList a = new LinkedList();
    public final LinkedList b = new LinkedList();

    public final void a(ix1.a aVar) {
        this.b.add(aVar);
    }

    public final void b(ix1.b bVar) {
        this.a.add(bVar);
    }

    public final void c(hx1.a aVar) {
        for (ix1.a aVar2 : this.b) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            String strA = aVar2.a(aVar);
            if (TBSdkLog.h(TBSdkLog.LogEnable.DebugEnable)) {
                TBSdkLog.b("mtopsdk.AbstractFilterManager", aVar.h, "[callback]execute AfterFilter: " + aVar2.getName() + ",time(ms)= " + (System.currentTimeMillis() - jCurrentTimeMillis));
            }
            if ("STOP".equals(strA)) {
                if (TBSdkLog.h(TBSdkLog.LogEnable.InfoEnable)) {
                    TBSdkLog.g("mtopsdk.AbstractFilterManager", aVar.h, "[callback]execute AfterFilter: " + aVar2.getName() + ",result=" + strA);
                    return;
                }
                return;
            }
        }
    }

    public final void d(String str, hx1.a aVar) {
        boolean zC = c3.c(str);
        for (ix1.b bVar : this.a) {
            if (!zC) {
                if (str.equals(bVar.getName())) {
                    if (TBSdkLog.h(TBSdkLog.LogEnable.InfoEnable)) {
                        TBSdkLog.g("mtopsdk.AbstractFilterManager", aVar.h, "[start]jump to beforeFilter:".concat(str));
                    }
                    zC = true;
                } else {
                    continue;
                }
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            String strB = bVar.b(aVar);
            if (TBSdkLog.h(TBSdkLog.LogEnable.DebugEnable)) {
                TBSdkLog.b("mtopsdk.AbstractFilterManager", aVar.h, "[start]execute BeforeFilter: " + bVar.getName() + ",time(ms)= " + (System.currentTimeMillis() - jCurrentTimeMillis));
            }
            if (strB == null || "STOP".equals(strB)) {
                if (TBSdkLog.h(TBSdkLog.LogEnable.InfoEnable)) {
                    TBSdkLog.g("mtopsdk.AbstractFilterManager", aVar.h, "[start]execute BeforeFilter: " + bVar.getName() + ",result=" + strB);
                    return;
                }
                return;
            }
        }
    }
}
