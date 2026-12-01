package anetwork.channel.unified;

import android.text.TextUtils;
import anet.channel.statist.RequestStatistic;
import anet.channel.util.ALog;
import anetwork.channel.aidl.DefaultFinishEvent;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import u3.q;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class b implements d {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public volatile boolean f4368a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public volatile l3.b f4369b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public g f4370c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f4371d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f4372e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public l3.c f4373f;

    public class a implements anet.channel.j {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public a() {
        }

        @Override // anet.channel.j
        public final void onDataReceive(a3.a aVar, boolean z10) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-906123897")) {
                iSurgeon.surgeon$dispatch("-906123897", new Object[]{this, aVar, Boolean.valueOf(z10)});
                return;
            }
            if (b.this.f4370c.f4422d.get()) {
                return;
            }
            b bVar = b.this;
            int i10 = bVar.f4372e + 1;
            bVar.f4372e = i10;
            a4.a aVar2 = bVar.f4370c.f4420b;
            if (aVar2 != null) {
                aVar2.onDataReceiveSize(i10, bVar.f4371d, aVar);
            }
        }

        @Override // anet.channel.j
        public final void onFinish(int i10, String str, RequestStatistic requestStatistic) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "145436301")) {
                iSurgeon.surgeon$dispatch("145436301", new Object[]{this, Integer.valueOf(i10), str, requestStatistic});
                return;
            }
            if (b.this.f4370c.f4422d.getAndSet(true)) {
                return;
            }
            ALog.f("anet.DegradeTask", "[onFinish]", b.this.f4370c.f4421c, "code", Integer.valueOf(i10), "msg", str);
            b.this.f4370c.d();
            requestStatistic.isDone.set(true);
            b bVar = b.this;
            a4.a aVar = bVar.f4370c.f4420b;
            if (aVar != null) {
                aVar.onFinish(new DefaultFinishEvent(i10, str, bVar.f4373f));
            }
        }

        @Override // anet.channel.j
        public final void onResponseCode(int i10, Map<String, List<String>> map) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1416129831")) {
                iSurgeon.surgeon$dispatch("-1416129831", new Object[]{this, Integer.valueOf(i10), map});
                return;
            }
            if (b.this.f4370c.f4422d.get()) {
                return;
            }
            b.this.f4370c.d();
            x3.a.d(b.this.f4370c.f4419a.c(), map);
            b.this.f4371d = u3.h.e(map);
            a4.a aVar = b.this.f4370c.f4420b;
            if (aVar != null) {
                aVar.onResponseCode(i10, map);
            }
        }
    }

    @Override // l3.a
    public final void cancel() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "607961943")) {
            iSurgeon.surgeon$dispatch("607961943", new Object[]{this});
            return;
        }
        this.f4368a = true;
        if (this.f4369b != null) {
            this.f4369b.cancel();
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2095011310")) {
            iSurgeon.surgeon$dispatch("2095011310", new Object[]{this});
            return;
        }
        if (this.f4368a) {
            return;
        }
        if (this.f4370c.f4419a.e()) {
            String strB = x3.a.b(this.f4370c.f4419a.c());
            if (!TextUtils.isEmpty(strB)) {
                l3.c.a aVarF = this.f4373f.f();
                String str = (String) Collections.unmodifiableMap(this.f4373f.f14517f).get("Cookie");
                if (!TextUtils.isEmpty(str)) {
                    strB = q.b(str, "; ", strB);
                }
                aVarF.a("Cookie", strB);
                this.f4373f = aVarF.b();
            }
        }
        this.f4373f.f14529r.degraded = 2;
        if (this.f4373f.f14529r.reqTaskStart <= 0) {
            this.f4373f.f14529r.reqTaskStart = System.currentTimeMillis();
        }
        this.f4373f.f14529r.sendBeforeTime = System.currentTimeMillis() - this.f4373f.f14529r.reqStart;
        anet.channel.session.g.c(this.f4373f, new a());
    }
}
