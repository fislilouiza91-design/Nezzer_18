package ec;

import com.alibaba.aliexpress.gundam.netengine.config.GdmEngineMode;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class l {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f13148a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f13149b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f13150c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public GdmEngineMode f13151d;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String f13154g;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f13159l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f13160m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public String f13161n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public String f13162o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public String f13163p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public long f13164q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public long f13165r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public long f13166s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public String f13167t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public String f13168u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public long f13169v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public long f13170w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public long f13171x;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f13152e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f13153f = 0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f13155h = 0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public long f13156i = 0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public long f13157j = 0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public long f13158k = 0;

    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "4895061")) {
            return (String) iSurgeon.surgeon$dispatch("4895061", new Object[]{this});
        }
        StringBuilder sb2 = new StringBuilder("NetStatisticData{api='");
        sb2.append(this.f13148a);
        sb2.append("', eagleEyeTraceId='");
        sb2.append(this.f13161n);
        sb2.append("', protocal='");
        sb2.append(this.f13150c);
        sb2.append("', apiTime=");
        sb2.append(this.f13152e);
        sb2.append(", serverRT=");
        sb2.append(this.f13162o);
        sb2.append(", totalCostTime=");
        sb2.append(this.f13153f);
        sb2.append(", connectChain='");
        sb2.append(this.f13154g);
        sb2.append("', isFromCache='");
        sb2.append(this.f13159l);
        sb2.append("', hasSentRequest='");
        sb2.append(this.f13160m);
        sb2.append("', tcpSegment=");
        sb2.append(this.f13155h);
        sb2.append(", reqSize=");
        sb2.append(this.f13157j);
        sb2.append(", recvSize=");
        sb2.append(this.f13158k);
        sb2.append(", connectTime=0, streamFirstResCallbackDuration=");
        sb2.append(this.f13169v);
        sb2.append(", streamFirstResCbStartNetDuration=");
        sb2.append(this.f13170w);
        sb2.append(", oneWayTime_ANet=");
        return androidx.appcompat.view.menu.a.b(sb2, this.f13171x, '}');
    }
}
