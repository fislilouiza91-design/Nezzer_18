package anetwork.channel.unified;

import android.text.TextUtils;
import anet.channel.SessionCenter;
import anet.channel.statist.RequestStatistic;
import anet.channel.util.ALog;
import anetwork.channel.aidl.DefaultFinishEvent;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import u3.q;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class h implements d {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public g f4427a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public l3.c f4428b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f4429c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f4430d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public AtomicBoolean f4431e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public volatile boolean f4432f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public volatile l3.a f4433g;

    public class a implements anet.channel.j {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ anet.channel.k f4434a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ l3.c f4435b;

        public a(anet.channel.k kVar, l3.c cVar) {
            this.f4434a = kVar;
            this.f4435b = cVar;
        }

        @Override // anet.channel.j
        public final void onDataReceive(a3.a aVar, boolean z10) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1066919563")) {
                iSurgeon.surgeon$dispatch("1066919563", new Object[]{this, aVar, Boolean.valueOf(z10)});
                return;
            }
            if (!h.this.f4431e.get() || h.this.f4432f || h.this.f4427a.f4422d.get()) {
                return;
            }
            h hVar = h.this;
            int i10 = hVar.f4430d + 1;
            hVar.f4430d = i10;
            a4.a aVar2 = hVar.f4427a.f4420b;
            if (aVar2 != null) {
                aVar2.onDataReceiveSize(i10, hVar.f4429c, aVar);
            }
        }

        @Override // anet.channel.j
        public final void onFinish(int i10, String str, RequestStatistic requestStatistic) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1351281519")) {
                iSurgeon.surgeon$dispatch("-1351281519", new Object[]{this, Integer.valueOf(i10), str, requestStatistic});
                return;
            }
            if (!h.this.f4431e.get() || h.this.f4432f || h.this.f4427a.f4422d.getAndSet(true)) {
                return;
            }
            ALog.f("anet.StandbyRequestTask", "[onFinish]", h.this.f4427a.f4421c, "code", Integer.valueOf(i10), "msg", str);
            requestStatistic.setConnType(this.f4434a.getConnType());
            requestStatistic.setIPAndPort(this.f4434a.getIp(), this.f4434a.getPort());
            h.this.f4427a.d();
            requestStatistic.isDone.set(true);
            a4.a aVar = h.this.f4427a.f4420b;
            if (aVar != null) {
                aVar.onFinish(new DefaultFinishEvent(i10, str, this.f4435b));
            }
        }

        @Override // anet.channel.j
        public final void onResponseCode(int i10, Map<String, List<String>> map) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-248632611")) {
                iSurgeon.surgeon$dispatch("-248632611", new Object[]{this, Integer.valueOf(i10), map});
                return;
            }
            if (h.this.f4427a.f4422d.get() || h.this.f4432f) {
                return;
            }
            if (h.this.f4427a.f4424f == null || !h.this.f4427a.f4424f.b()) {
                h.this.f4427a.a();
                if (i10 != 200) {
                    return;
                }
                h.this.f4431e.set(true);
                h.this.f4427a.d();
                x3.a.d(h.this.f4427a.f4419a.c(), map);
                h.this.f4429c = u3.h.e(map);
                a4.a aVar = h.this.f4427a.f4420b;
                if (aVar != null) {
                    aVar.onResponseCode(i10, map);
                }
            }
        }
    }

    public final boolean a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "438838870") ? ((Boolean) iSurgeon.surgeon$dispatch("438838870", new Object[]{this})).booleanValue() : this.f4432f;
    }

    public final boolean b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1696403810") ? ((Boolean) iSurgeon.surgeon$dispatch("-1696403810", new Object[]{this})).booleanValue() : this.f4431e.get();
    }

    @Override // l3.a
    public final void cancel() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "676288603")) {
            iSurgeon.surgeon$dispatch("676288603", new Object[]{this});
            return;
        }
        this.f4432f = true;
        if (this.f4433g != null) {
            this.f4433g.cancel();
        }
    }

    /* JADX WARN: Code duplicated, block: B:27:0x00dc  */
    @Override // java.lang.Runnable
    public final void run() {
        anet.channel.k kVarG;
        l3.c.a aVarF;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-284655766")) {
            iSurgeon.surgeon$dispatch("-284655766", new Object[]{this});
            return;
        }
        ALog.f("anet.StandbyRequestTask", "[StandbyRequestTask] run", this.f4427a.f4421c, "isCanceled", Boolean.valueOf(this.f4432f), "isDone", Boolean.valueOf(this.f4427a.f4422d.get()));
        if (this.f4432f || this.f4427a.f4422d.get() || anet.channel.g.d() == null || (kVarG = SessionCenter.getInstance().getStandbySessionInstance(this.f4427a.f4419a.f4331b.f14513b).g(this.f4427a.f4421c)) == null) {
            return;
        }
        ALog.f("anet.StandbyRequestTask", "[StandbyRequestTask] has standby session, send request", this.f4427a.f4421c, "session", kVarG);
        l3.c cVarB = this.f4428b;
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "967564388")) {
            cVarB = (l3.c) iSurgeon2.surgeon$dispatch("967564388", new Object[]{this, cVarB});
        } else {
            g gVar = this.f4427a;
            if (gVar.f4419a.e()) {
                String strB = x3.a.b(gVar.f4419a.c());
                if (TextUtils.isEmpty(strB)) {
                    aVarF = null;
                } else {
                    aVarF = cVarB.f();
                    String str = (String) Collections.unmodifiableMap(cVarB.f14517f).get("Cookie");
                    if (!TextUtils.isEmpty(str)) {
                        strB = q.b(str, "; ", strB);
                    }
                    aVarF.a("Cookie", strB);
                }
            } else {
                aVarF = null;
            }
            if (aVarF != null) {
                cVarB = aVarF.b();
            }
        }
        RequestStatistic requestStatistic = this.f4427a.f4419a.f4338i;
        this.f4433g = kVarG.request(cVarB, new a(kVarG, cVarB));
    }
}
