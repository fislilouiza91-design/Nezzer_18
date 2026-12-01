package f3;

import anet.channel.statist.RequestStatistic;
import anet.channel.util.ALog;
import com.taobao.analysis.FlowCenter;
import w3.b;
import x2.c;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static volatile C0115a f13282a = new C0115a(null);

    /* JADX INFO: renamed from: f3.a$a, reason: collision with other inner class name */
    public static class C0115a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final c f13283a;

        public C0115a(c cVar) {
            this.f13283a = cVar;
        }

        public final void a(RequestStatistic requestStatistic) {
            int i10;
            c cVar = this.f13283a;
            if (cVar == null || !cVar.f16860a) {
                return;
            }
            ALog.c("DefaultNetworkAnalysis", "commitFlow", null, new Object[0]);
            if (b.L && (requestStatistic.useMultiPath == 1 || requestStatistic.isMPQuic)) {
                ALog.c("DefaultNetworkAnalysis", "multiPath commitFlow", null, new Object[0]);
                i10 = requestStatistic.isMPQuic ? 2 : requestStatistic.useMultiPath == 1 ? 1 : 0;
            } else {
                i10 = 0;
            }
            try {
                FlowCenter.getInstance().commitFlow(i10, requestStatistic.f_refer, requestStatistic.url, requestStatistic.sendDataSize, requestStatistic.recDataSize, requestStatistic.rspEnd, requestStatistic.sendStart);
            } catch (Throwable unused) {
            }
        }
    }
}
