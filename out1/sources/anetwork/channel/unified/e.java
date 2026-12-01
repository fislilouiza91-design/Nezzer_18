package anetwork.channel.unified;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Handler;
import android.os.Looper;
import android.preference.PreferenceManager;
import android.text.TextUtils;
import android.widget.Toast;
import anet.channel.statist.RequestStatistic;
import anet.channel.util.ALog;
import anetwork.channel.aidl.DefaultFinishEvent;
import aq0.a0;
import com.alibaba.felin.core.countdown.FelinCountDownView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import u3.q;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class e implements d {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final AtomicBoolean f4377h = new AtomicBoolean(false);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final Handler f4378i = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public volatile boolean f4379a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public volatile l3.a f4380b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public g f4381c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f4382d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f4383e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public l3.c f4384f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public AtomicBoolean f4385g;

    public class a implements anet.channel.j {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ RequestStatistic f4386a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ anet.channel.session.i f4387b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ l3.c f4388c;

        public a(RequestStatistic requestStatistic, anet.channel.session.i iVar, l3.c cVar) {
            this.f4386a = requestStatistic;
            this.f4387b = iVar;
            this.f4388c = cVar;
        }

        @Override // anet.channel.j
        public final void onDataReceive(a3.a aVar, boolean z10) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1334573697")) {
                iSurgeon.surgeon$dispatch("-1334573697", new Object[]{this, aVar, Boolean.valueOf(z10)});
                return;
            }
            if (!e.this.f4385g.get() || e.this.f4379a || e.this.f4381c.f4422d.get()) {
                return;
            }
            e eVar = e.this;
            int i10 = eVar.f4383e + 1;
            eVar.f4383e = i10;
            a4.a aVar2 = eVar.f4381c.f4420b;
            if (aVar2 != null) {
                aVar2.onDataReceiveSize(i10, eVar.f4382d, aVar);
            }
        }

        @Override // anet.channel.j
        public final void onFinish(int i10, String str, RequestStatistic requestStatistic) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1519174789")) {
                iSurgeon.surgeon$dispatch("1519174789", new Object[]{this, Integer.valueOf(i10), str, requestStatistic});
                return;
            }
            if (!e.this.f4385g.get() || e.this.f4379a) {
                return;
            }
            if (i10 == -406 || i10 == -405) {
                z2.b.a().getClass();
            }
            if (e.this.f4381c.f4422d.getAndSet(true)) {
                return;
            }
            ALog.f("anet.MultiPathTask", "[onFinish]", e.this.f4381c.f4421c, "code", Integer.valueOf(i10), "msg", str);
            requestStatistic.useMultiPath = 1;
            requestStatistic.setConnType(this.f4387b.getConnType());
            requestStatistic.setIPAndPort(this.f4387b.getIp(), this.f4387b.getPort());
            e.this.f4381c.d();
            requestStatistic.isDone.set(true);
            a4.a aVar = e.this.f4381c.f4420b;
            if (aVar != null) {
                aVar.onFinish(new DefaultFinishEvent(i10, str, this.f4388c));
            }
        }

        @Override // anet.channel.j
        public final void onResponseCode(int i10, Map<String, List<String>> map) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-404175663")) {
                iSurgeon.surgeon$dispatch("-404175663", new Object[]{this, Integer.valueOf(i10), map});
                return;
            }
            if (e.this.f4381c.f4422d.get() || e.this.f4379a) {
                return;
            }
            if (e.this.f4381c.f4425g == null || !e.this.f4381c.f4425g.b()) {
                e.this.f4381c.c();
                if (i10 != 200) {
                    return;
                }
                e.this.f4385g.set(true);
                this.f4386a.useMultiPath = 1;
                e.this.f4381c.d();
                x3.a.d(e.this.f4381c.f4419a.c(), map);
                e.this.f4382d = u3.h.e(map);
                a4.a aVar = e.this.f4381c.f4420b;
                if (aVar != null) {
                    aVar.onResponseCode(i10, map);
                }
            }
        }
    }

    public static final class b implements Runnable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ SharedPreferences f4390a;

        public b(SharedPreferences sharedPreferences) {
            this.f4390a = sharedPreferences;
        }

        @Override // java.lang.Runnable
        public final void run() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1119626436")) {
                iSurgeon.surgeon$dispatch("1119626436", new Object[]{this});
                return;
            }
            String str = w3.b.E;
            if (TextUtils.isEmpty(str)) {
                return;
            }
            Toast.makeText(anet.channel.g.d(), str, 0).show();
            this.f4390a.edit().putLong("network_toast_tire_time", System.currentTimeMillis()).apply();
        }
    }

    public static void c() {
        Context contextD;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1212385634")) {
            iSurgeon.surgeon$dispatch("1212385634", new Object[0]);
            return;
        }
        if (!f4377h.compareAndSet(false, true) || (contextD = anet.channel.g.d()) == null) {
            return;
        }
        SharedPreferences defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(contextD);
        if (System.currentTimeMillis() - defaultSharedPreferences.getLong("network_toast_tire_time", 0L) > ((long) w3.b.F) * FelinCountDownView.HOURS_MILL) {
            f4378i.post(new b(defaultSharedPreferences));
        }
    }

    public final boolean a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "598912842") ? ((Boolean) iSurgeon.surgeon$dispatch("598912842", new Object[]{this})).booleanValue() : this.f4379a;
    }

    public final boolean b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1881673582") ? ((Boolean) iSurgeon.surgeon$dispatch("-1881673582", new Object[]{this})).booleanValue() : this.f4385g.get();
    }

    @Override // l3.a
    public final void cancel() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1271692111")) {
            iSurgeon.surgeon$dispatch("1271692111", new Object[]{this});
            return;
        }
        this.f4379a = true;
        if (this.f4380b != null) {
            this.f4380b.cancel();
        }
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0095  */
    @Override // java.lang.Runnable
    public final void run() {
        Context contextD;
        l3.c.a aVarF;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1171480822")) {
            iSurgeon.surgeon$dispatch("1171480822", new Object[]{this});
            return;
        }
        if (this.f4379a || this.f4381c.f4422d.get() || (contextD = anet.channel.g.d()) == null) {
            return;
        }
        ALog.e("anet.MultiPathTask", "start multi path request.", this.f4381c.f4421c, new Object[0]);
        c();
        l3.c cVarB = this.f4384f;
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-153200552")) {
            cVarB = (l3.c) iSurgeon2.surgeon$dispatch("-153200552", new Object[]{this, cVarB});
        } else {
            g gVar = this.f4381c;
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
        anetwork.channel.entity.i iVar = this.f4381c.f4419a;
        u3.i iVar2 = iVar.f4331b.f14513b;
        RequestStatistic requestStatistic = iVar.f4338i;
        anet.channel.session.i iVar3 = new anet.channel.session.i(contextD, new e3.a(q.b(iVar2.f16355a, "://", iVar2.f16356b), a0.b(new StringBuilder(), this.f4381c.f4421c, "_mc"), null));
        iVar3.a();
        this.f4380b = iVar3.request(cVarB, new a(requestStatistic, iVar3, cVarB));
    }
}
