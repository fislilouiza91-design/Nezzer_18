package ef;

import android.taobao.windvane.webview.c;
import androidx.core.util.Pair;
import anetwork.channel.statist.StatisticData;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public String A;
    public int C;
    public int D;
    public int E;
    public int F;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f52145a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f52146b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f52147c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f52148d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f52149e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f52150f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f52152h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public long f52153i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f52154j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public StatisticData f52155k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public List<Pair<String, String>> f52156l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public String f52157m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public String f52158n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public Throwable f52159o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f52160p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f52161q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f52162r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f52163s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public long f52164t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public String f52165u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public String f52166v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public String f52167w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public String f52168x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public String f52169y;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Map<String, List<String>> f52151g = new HashMap();

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public int f52170z = -1;
    public boolean B = false;
    public boolean G = false;

    public final void a(String str, String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "263389200")) {
            iSurgeon.surgeon$dispatch("263389200", new Object[]{this, str, str2});
            return;
        }
        if (this.f52156l == null) {
            this.f52156l = new ArrayList();
        }
        this.f52156l.add(new Pair<>(str, str2));
    }

    public final List<Pair<String, String>> b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "650197537") ? (List) iSurgeon.surgeon$dispatch("650197537", new Object[]{this}) : this.f52156l;
    }

    public final void c(List<Pair<String, String>> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-15285045")) {
            iSurgeon.surgeon$dispatch("-15285045", new Object[]{this, list});
        } else {
            this.f52156l = list;
        }
    }

    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "291833758")) {
            return (String) iSurgeon.surgeon$dispatch("291833758", new Object[]{this});
        }
        StringBuilder sb2 = new StringBuilder("TrackInfo{startTimeStamp=");
        sb2.append(this.f52145a);
        sb2.append(", firstByteTimeStamp=");
        sb2.append(this.f52146b);
        sb2.append(", downloadStartTimeStamp=");
        sb2.append(this.f52148d);
        sb2.append(", downloadFinishTimeStamp=");
        sb2.append(this.f52149e);
        sb2.append(", finishTimeStamp=");
        sb2.append(this.f52150f);
        sb2.append(", headerMultimap=");
        sb2.append(this.f52151g);
        sb2.append(", cacheSizeLimit=");
        sb2.append(this.f52152h);
        sb2.append(", cacheThreshold=");
        sb2.append(this.f52153i);
        sb2.append(", smallCacheEnable=false, enablePicThread=");
        sb2.append(this.f52154j);
        sb2.append(", oneWayTime=0, statisticData=");
        sb2.append(this.f52155k);
        sb2.append(", trackInfoPairs=");
        sb2.append(this.f52156l);
        sb2.append(", protocol='");
        sb2.append(this.f52157m);
        sb2.append("', url='");
        sb2.append(this.f52158n);
        sb2.append("', throwable=");
        sb2.append(this.f52159o);
        sb2.append(", newRefactor=");
        sb2.append(this.f52160p);
        sb2.append(", netWorkEnable=");
        sb2.append(this.f52161q);
        sb2.append(", asyncNetWork=");
        sb2.append(this.f52162r);
        sb2.append(", logBefore=false, statusCode=");
        sb2.append(this.f52163s);
        sb2.append(", size=");
        sb2.append(this.f52164t);
        sb2.append(", area='");
        sb2.append(this.f52165u);
        sb2.append("', scene='");
        sb2.append(this.f52166v);
        sb2.append("', tag='");
        sb2.append(this.f52167w);
        sb2.append("', bizType='");
        sb2.append(this.f52168x);
        sb2.append("', page='");
        sb2.append(this.f52169y);
        sb2.append("', skip=false, cacheFrom=");
        sb2.append(this.f52170z);
        sb2.append(", originUrl='");
        sb2.append(this.A);
        sb2.append("', urlInfo='null', sourceWidth=");
        sb2.append(this.C);
        sb2.append(", sourceHeight=");
        sb2.append(this.D);
        sb2.append(", requestedWidth=");
        sb2.append(this.E);
        sb2.append(", requestedHeight=");
        return c.a(sb2, this.F, '}');
    }
}
