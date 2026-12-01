package hy1;

import java.util.LinkedList;
import mtopsdk.common.util.TBSdkLog;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LinkedList f55470a = new LinkedList();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final LinkedList f55471b = new LinkedList();

    public final void a(gy1.g gVar) {
        for (iy1.a aVar : this.f55471b) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            String strC = aVar.c(gVar);
            if (TBSdkLog.h(TBSdkLog.LogEnable.DebugEnable)) {
                TBSdkLog.b("ssr.AbstractSsrFilterManager", gVar.f54183b, "[callback]execute AfterFilter: " + aVar.getName() + ",time(ms)= " + (System.currentTimeMillis() - jCurrentTimeMillis));
            }
            if ("STOP".equals(strC)) {
                if (TBSdkLog.h(TBSdkLog.LogEnable.InfoEnable)) {
                    TBSdkLog.g("ssr.AbstractSsrFilterManager", gVar.f54183b, "[callback]execute AfterFilter: " + aVar.getName() + ",result=" + strC);
                    return;
                }
                return;
            }
        }
    }

    public final void b(gy1.g gVar) {
        for (iy1.b bVar : this.f55470a) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            String strD = bVar.d(gVar);
            if (TBSdkLog.h(TBSdkLog.LogEnable.DebugEnable)) {
                TBSdkLog.b("ssr.AbstractSsrFilterManager", gVar.f54183b, "[start]execute BeforeFilter: " + bVar.getName() + ",time(ms)= " + (System.currentTimeMillis() - jCurrentTimeMillis));
            }
            if ("STOP".equals(strD)) {
                if (TBSdkLog.h(TBSdkLog.LogEnable.InfoEnable)) {
                    TBSdkLog.g("ssr.AbstractSsrFilterManager", gVar.f54183b, "[start]execute BeforeFilter: " + bVar.getName() + ",result=" + strD);
                    return;
                }
                return;
            }
        }
    }
}
