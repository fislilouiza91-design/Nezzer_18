package ec;

import com.alibaba.aliexpress.gundam.netengine.config.GdmEngineMode;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class l {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f52092a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f52093b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f52094c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public GdmEngineMode f52095d;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String f52098g;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f52103l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f52104m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public String f52105n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public String f52106o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public String f52107p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public long f52108q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public long f52109r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public long f52110s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public String f52111t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public String f52112u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public long f52113v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public long f52114w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public long f52115x;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f52096e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f52097f = 0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f52099h = 0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public long f52100i = 0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public long f52101j = 0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public long f52102k = 0;

    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "4895061")) {
            return (String) iSurgeon.surgeon$dispatch("4895061", new Object[]{this});
        }
        StringBuilder sb2 = new StringBuilder("NetStatisticData{api='");
        sb2.append(this.f52092a);
        sb2.append("', eagleEyeTraceId='");
        sb2.append(this.f52105n);
        sb2.append("', protocal='");
        sb2.append(this.f52094c);
        sb2.append("', apiTime=");
        sb2.append(this.f52096e);
        sb2.append(", serverRT=");
        sb2.append(this.f52106o);
        sb2.append(", totalCostTime=");
        sb2.append(this.f52097f);
        sb2.append(", connectChain='");
        sb2.append(this.f52098g);
        sb2.append("', isFromCache='");
        sb2.append(this.f52103l);
        sb2.append("', hasSentRequest='");
        sb2.append(this.f52104m);
        sb2.append("', tcpSegment=");
        sb2.append(this.f52099h);
        sb2.append(", reqSize=");
        sb2.append(this.f52101j);
        sb2.append(", recvSize=");
        sb2.append(this.f52102k);
        sb2.append(", connectTime=0, streamFirstResCallbackDuration=");
        sb2.append(this.f52113v);
        sb2.append(", streamFirstResCbStartNetDuration=");
        sb2.append(this.f52114w);
        sb2.append(", oneWayTime_ANet=");
        return androidx.appcompat.view.menu.a.b(sb2, this.f52115x, '}');
    }
}
