package anet.channel.session;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import anet.channel.SessionCenter;
import anet.channel.entity.ConnType;
import anet.channel.statist.RequestStatistic;
import anet.channel.strategy.n;
import anet.channel.util.ALog;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import u3.q;
import u3.r;
import u3.s;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class i extends anet.channel.k {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final r f3927a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public volatile boolean f3928b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public volatile boolean f3929c;

    public class a implements Runnable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ l3.c f3930a;

        public a(l3.c cVar) {
            this.f3930a = cVar;
        }

        @Override // java.lang.Runnable
        public final void run() {
            int iB;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "234795265")) {
                iSurgeon.surgeon$dispatch("234795265", new Object[]{this});
                return;
            }
            if (!i.this.f3929c || i.this.f3928b) {
                iB = g.a(this.f3930a).f3922a;
            } else {
                iB = o3.a.a() ? o3.a.b(this.f3930a) : n3.b.b(this.f3930a);
            }
            if (iB > 0) {
                i.this.notifyStatus(4, new e3.b());
            } else {
                i.this.handleCallbacks(256, new e3.b(iB, "Http connect fail"));
            }
        }
    }

    public class b implements anet.channel.j {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ l3.c f3932a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ anet.channel.j f3933b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ RequestStatistic f3934c;

        public b(l3.c cVar, anet.channel.j jVar, RequestStatistic requestStatistic) {
            this.f3932a = cVar;
            this.f3933b = jVar;
            this.f3934c = requestStatistic;
        }

        @Override // anet.channel.j
        public final void onDataReceive(a3.a aVar, boolean z10) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-152048096")) {
                iSurgeon.surgeon$dispatch("-152048096", new Object[]{this, aVar, Boolean.valueOf(z10)});
            } else {
                this.f3933b.onDataReceive(aVar, z10);
            }
        }

        @Override // anet.channel.j
        public final void onFinish(int i10, String str, RequestStatistic requestStatistic) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1591479910")) {
                iSurgeon.surgeon$dispatch("1591479910", new Object[]{this, Integer.valueOf(i10), str, requestStatistic});
                return;
            }
            if (i10 <= 0 && i10 != -204) {
                i.this.handleCallbacks(2, new e3.b(0, "Http connect fail"));
            }
            this.f3933b.onFinish(i10, str, requestStatistic);
        }

        @Override // anet.channel.j
        public final void onResponseCode(int i10, Map<String, List<String>> map) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1111758030")) {
                iSurgeon.surgeon$dispatch("-1111758030", new Object[]{this, Integer.valueOf(i10), map});
                return;
            }
            ALog.f("awcn.HttpSession", CodeInputView.EMPTY_TEXT, this.f3932a.f14523l, "httpStatusCode", Integer.valueOf(i10));
            ALog.f("awcn.HttpSession", CodeInputView.EMPTY_TEXT, this.f3932a.f14523l, "response headers", map);
            this.f3933b.onResponseCode(i10, map);
            this.f3934c.serverRT = u3.h.g(map);
            this.f3934c.eagleEyeId = u3.h.c("eagleeye-traceid", map);
            this.f3934c.isHitCache = u3.h.d(map);
            if (anet.channel.b.Q0()) {
                this.f3934c.phaseTime = u3.h.f(map);
            }
            i.this.handleResponseCode(this.f3932a, i10);
            i.this.handleResponseHeaders(this.f3932a, map);
        }
    }

    public class c implements Runnable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ l3.c f3936a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ b f3937b;

        public c(l3.c cVar, b bVar) {
            this.f3936a = cVar;
            this.f3937b = bVar;
        }

        @Override // java.lang.Runnable
        public final void run() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "914853635")) {
                iSurgeon.surgeon$dispatch("914853635", new Object[]{this});
                return;
            }
            this.f3936a.f14529r.sendBeforeTime = System.currentTimeMillis() - this.f3936a.f14529r.reqStart;
            if (!i.this.f3929c || i.this.f3928b) {
                g.b(this.f3936a, this.f3937b, i.this.f3928b);
                return;
            }
            try {
                if (o3.a.a()) {
                    o3.a.g(this.f3936a, this.f3937b);
                } else {
                    n3.b.h(this.f3936a, this.f3937b);
                }
            } catch (Throwable th2) {
                ALog.f("awcn.HttpSession", "try OkHttp request error.", this.f3936a.f14523l, Log.getStackTraceString(th2));
                l3.c cVar = this.f3936a;
                cVar.f14529r.useOkHttp = -1;
                g.b(cVar, this.f3937b, i.this.f3928b);
            }
        }
    }

    public i(Context context, e3.a aVar) {
        super(context, aVar);
        this.f3928b = false;
        this.f3929c = false;
        if (this.mConnStrategy == null) {
            String str = this.mHost;
            this.mConnType = (str == null || !str.startsWith("https")) ? ConnType.f3826d : ConnType.f3827e;
        } else if (anet.channel.b.u0() && this.mConnType.equals(ConnType.f3827e)) {
            this.f3927a = new r(this.mRealHost);
        }
    }

    public final void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "537613788")) {
            iSurgeon.surgeon$dispatch("537613788", new Object[]{this, Boolean.TRUE});
        } else {
            this.f3928b = true;
        }
    }

    public final void b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1843771954")) {
            iSurgeon.surgeon$dispatch("1843771954", new Object[]{this, Boolean.TRUE});
        } else {
            this.f3929c = true;
        }
    }

    @Override // anet.channel.k
    public final void close() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1850959193")) {
            iSurgeon.surgeon$dispatch("-1850959193", new Object[]{this});
        } else {
            notifyStatus(6, null);
        }
    }

    @Override // anet.channel.k
    public final void connect() {
        anet.channel.strategy.d dVar;
        anet.channel.strategy.d dVar2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "683565045")) {
            iSurgeon.surgeon$dispatch("683565045", new Object[]{this});
            return;
        }
        try {
            ConnType connType = ConnType.f3828f;
            if (!connType.equals(this.mConnType) && (dVar2 = this.mConnStrategy) != null && dVar2.getIpSource() == 1) {
                notifyStatus(4, new e3.b());
                return;
            }
            if (!connType.equals(this.mConnType) && (dVar = this.mConnStrategy) != null && dVar.getStatus() == 1) {
                notifyStatus(4, new e3.b());
                return;
            }
            l3.c.a aVar = new l3.c.a();
            aVar.g(this.mHost);
            aVar.f14542l = this.mSeq;
            int iD = (int) (this.mConnTimeout * s.d());
            if (iD > 0) {
                aVar.f14543m = iD;
            }
            int iD2 = (int) (this.mReadTimeout * s.d());
            if (iD2 > 0) {
                aVar.f14544n = iD2;
            }
            aVar.f14538h = false;
            r rVar = this.f3927a;
            if (rVar != null) {
                aVar.f14540j = rVar;
            }
            if (this.mIpToHost) {
                aVar.a("Host", this.mIp);
            }
            if (anet.channel.b.z() && u3.j.h() && s3.b.c(this.mIp)) {
                try {
                    this.mConnectIp = u3.j.b(this.mIp);
                } catch (Exception unused) {
                }
            }
            ALog.e("awcn.HttpSession", "HttpSession connect", null, "host", this.mHost, "ip", this.mConnectIp, "port", Integer.valueOf(this.mPort));
            l3.c cVarB = aVar.b();
            cVarB.g(this.mPort, this.mConnectIp);
            if (ConnType.f3828f.equals(this.mConnType)) {
                this.f3929c = true;
            }
            t3.b.f(9, new a(cVarB));
        } catch (Throwable th2) {
            ALog.d("awcn.HttpSession", "HTTP connect fail.", null, th2, new Object[0]);
        }
    }

    @Override // anet.channel.k
    public final Runnable getRecvTimeOutRunnable() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "787076907")) {
            return (Runnable) iSurgeon.surgeon$dispatch("787076907", new Object[]{this});
        }
        return null;
    }

    @Override // anet.channel.k
    public final boolean isAvailable() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-948626684")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-948626684", new Object[]{this})).booleanValue();
        }
        return this.mStatus == 4;
    }

    @Override // anet.channel.k
    public final boolean isReuse(anet.channel.k kVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1771491537")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1771491537", new Object[]{this, kVar})).booleanValue();
        }
        return false;
    }

    @Override // anet.channel.k
    public final boolean isSupportSmoothReconnect() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1325951307")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1325951307", new Object[]{this})).booleanValue();
        }
        return false;
    }

    @Override // anet.channel.k
    public final l3.a request(l3.c cVar, anet.channel.j jVar) {
        l3.c.a aVarF;
        Map<String, String> addonHeaders;
        anet.channel.strategy.d dVar;
        l3.c cVarB = cVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1721183667")) {
            return (l3.a) iSurgeon.surgeon$dispatch("-1721183667", new Object[]{this, cVarB, jVar});
        }
        l3.b bVar = l3.b.f14509c;
        RequestStatistic requestStatistic = cVarB != null ? cVarB.f14529r : new RequestStatistic(this.mRealHost, null);
        if (!this.f3928b) {
            requestStatistic.setConnType(this.mConnType);
        }
        if (requestStatistic.start == 0) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            requestStatistic.reqStart = jCurrentTimeMillis;
            requestStatistic.start = jCurrentTimeMillis;
        }
        requestStatistic.isComplex = this.mSessionStat.isComplex;
        if (cVarB == null || jVar == null) {
            if (jVar != null) {
                jVar.onFinish(-102, u3.g.a(-102), requestStatistic);
            }
            return bVar;
        }
        try {
            if (cVarB.f14528q != null || this.f3927a == null) {
                aVarF = null;
            } else {
                aVarF = cVarB.f();
                aVarF.f14540j = this.f3927a;
            }
            if (this.mIpToHost) {
                if (aVarF == null) {
                    aVarF = cVarB.f();
                }
                aVarF.a("Host", this.mIp);
            }
            if (anet.channel.b.x() && (dVar = this.mConnStrategy) != null && dVar.getAddonHeaders() != null) {
                if (aVarF == null) {
                    aVarF = cVarB.f();
                }
                for (Map.Entry<String, String> entry : this.mConnStrategy.getAddonHeaders().entrySet()) {
                    aVarF.a(entry.getKey(), entry.getValue());
                    ALog.f("awcn.HttpSession", "addonHeaders.", cVarB.f14523l, entry.getKey(), entry.getValue());
                }
            }
            if (anet.channel.b.S() && this.mConnStrategy != null) {
                if (aVarF == null) {
                    aVarF = cVarB.f();
                }
                String unionHostAndPath = SessionCenter.getUnionHostAndPath(cVarB.f14513b);
                String strB = n.a().b(unionHostAndPath);
                if (!TextUtils.isEmpty(strB) && !TextUtils.isEmpty(this.mConnStrategy.getCdnType())) {
                    Iterator<anet.channel.strategy.d> it = n.a().p(unionHostAndPath, true, null).iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            addonHeaders = null;
                            break;
                        }
                        anet.channel.strategy.d next = it.next();
                        if (next != null && next.getAddonHeaders() != null) {
                            addonHeaders = next.getAddonHeaders();
                            break;
                        }
                    }
                    if (addonHeaders != null) {
                        for (Map.Entry<String, String> entry2 : this.mConnStrategy.getAddonHeaders().entrySet()) {
                            aVarF.a(entry2.getKey(), entry2.getValue());
                            ALog.f("awcn.HttpSession", "use cname addonHeaders.", cVarB.f14523l, entry2.getKey(), entry2.getValue());
                        }
                    } else {
                        ALog.f("awcn.HttpSession", "use cname and cdn, no addonHeaders.", cVarB.f14523l, "url", cVarB.f14513b, "host", unionHostAndPath, "cname", strB, "cdnType", this.mConnStrategy.getCdnType());
                    }
                }
            }
            if (aVarF != null) {
                cVarB = aVarF.b();
            }
            if (this.mConnectIp == null) {
                String str = cVarB.f14513b.f16356b;
                if (anet.channel.b.z() && u3.j.h() && s3.b.c(str)) {
                    try {
                        this.mConnectIp = u3.j.b(str);
                    } catch (Exception unused) {
                    }
                }
            }
            String str2 = this.mConnectIp;
            int i10 = this.mPort;
            if (str2 != null) {
                if (cVarB.f14514c == null) {
                    cVarB.f14514c = new u3.i(cVarB.f14513b);
                }
                cVarB.f14514c.c(i10, str2);
            } else {
                cVarB.f14514c = null;
            }
            cVarB.f14515d = null;
            cVarB.h(this.mConnType.d());
            anet.channel.strategy.d dVar2 = this.mConnStrategy;
            if (dVar2 != null) {
                cVarB.f14529r.setIpInfo(dVar2.getIpSource(), this.mConnStrategy.getIpType());
                cVarB.f14529r.ipSortType = this.mConnStrategy.getIpSortType();
                cVarB.f14529r.cdnType = this.mConnStrategy.getCdnType();
            } else {
                cVarB.f14529r.setIpInfo(1, 1);
            }
            cVarB.f14529r.unit = this.unit;
            c cVar2 = new c(cVarB, new b(cVarB, jVar, requestStatistic));
            return this.f3928b ? new l3.b(t3.b.f16074f.submit(cVar2), cVarB.f14523l) : "picture".equals(cVarB.f14529r.threadPoolType) ? new l3.b(t3.b.e(cVar2), cVarB.f14523l) : new l3.b(t3.b.f(u3.m.a(cVarB), cVar2), cVarB.f14523l);
        } catch (Throwable th2) {
            jVar.onFinish(-101, q.b(u3.g.a(-101), ":", th2.toString()), requestStatistic);
            return bVar;
        }
    }

    @Override // anet.channel.k
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1746042209")) {
            return (String) iSurgeon.surgeon$dispatch("1746042209", new Object[]{this});
        }
        StringBuilder sb2 = new StringBuilder("Session@[");
        sb2.append(this.mSeq);
        sb2.append('|');
        return h.c(sb2, this.f3929c ? this.mConnType : "https", ']');
    }

    @Override // anet.channel.k
    public final void close(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "711264433")) {
            iSurgeon.surgeon$dispatch("711264433", new Object[]{this, str});
        } else {
            updateCloseReason(str);
            notifyStatus(6, null);
        }
    }

    @Override // anet.channel.k
    public final void close(boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1545114355")) {
            iSurgeon.surgeon$dispatch("-1545114355", new Object[]{this, Boolean.valueOf(z10)});
            return;
        }
        if (anet.channel.b.j0() && ConnType.f3828f.equals(getConnType())) {
            this.autoReCreate = z10;
        } else {
            this.autoReCreate = false;
        }
        close();
    }

    @Override // anet.channel.k
    public final void close(boolean z10, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1741533801")) {
            iSurgeon.surgeon$dispatch("-1741533801", new Object[]{this, Boolean.valueOf(z10), str});
        } else {
            this.autoReCreate = false;
            close(str);
        }
    }
}
