package com.alibaba.aliexpresshd.notification.headsup.scene;

import android.text.format.DateUtils;
import androidx.annotation.NonNull;
import androidx.core.app.z;
import com.alibaba.aliexpresshd.data.model.AgooPushMessage;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public abstract class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ng.a f8583a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final og.b f8584b;

    /* JADX INFO: renamed from: com.alibaba.aliexpresshd.notification.headsup.scene.a$a, reason: collision with other inner class name */
    public class RunnableC0074a implements Runnable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: com.alibaba.aliexpresshd.notification.headsup.scene.a$a$a, reason: collision with other inner class name */
        public class RunnableC0075a implements Runnable {
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ AgooPushMessage f8586a;

            public RunnableC0075a(AgooPushMessage agooPushMessage) {
                this.f8586a = agooPushMessage;
            }

            @Override // java.lang.Runnable
            public final void run() {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "1892374370")) {
                    iSurgeon.surgeon$dispatch("1892374370", new Object[]{this});
                    return;
                }
                StringBuilder sb2 = new StringBuilder();
                a aVar = a.this;
                sb2.append(aVar.b());
                sb2.append(" all condition success, notify show");
                sf.a.a("push_flow_", sb2.toString());
                aVar.f8584b.j(this.f8586a);
            }
        }

        public RunnableC0074a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "26271317")) {
                iSurgeon.surgeon$dispatch("26271317", new Object[]{this});
                return;
            }
            a aVar = a.this;
            AgooPushMessage agooPushMessageA = aVar.f8583a.a();
            if (agooPushMessageA == null) {
                sf.a.a("push_flow_xfw", aVar.b() + " no valid message, return");
                return;
            }
            if (a.a(aVar, agooPushMessageA)) {
                uf.a.b(new RunnableC0075a(agooPushMessageA));
                return;
            }
            rg.b.b(agooPushMessageA, aVar.b());
            sf.a.a("push_flow_xfw", aVar.b() + " app notification setting disable, return");
        }
    }

    public a(@NonNull ng.a aVar, @NonNull og.b bVar) {
        this.f8583a = aVar;
        this.f8584b = bVar;
        bVar.i(b());
    }

    public static boolean a(a aVar, AgooPushMessage agooPushMessage) {
        aVar.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "427451330")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("427451330", new Object[]{aVar, agooPushMessage})).booleanValue();
        }
        aVar.d();
        return true;
    }

    public final String b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1471114570") ? (String) iSurgeon.surgeon$dispatch("1471114570", new Object[]{this}) : c().name();
    }

    public abstract ScenesEvent.TYPE c();

    public abstract boolean d();

    public abstract boolean e();

    public abstract boolean f();

    /* JADX WARN: Code duplicated, block: B:40:0x0167  */
    public final void g() {
        boolean zA;
        boolean zBooleanValue;
        boolean zBooleanValue2 = false;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-274245")) {
            iSurgeon.surgeon$dispatch("-274245", new Object[]{this});
            return;
        }
        sf.a.a("push_flow_xfw", b() + " trigger start");
        rg.b.l(b());
        Boolean bool = Boolean.FALSE;
        if (!((Boolean) wf.b.e(bool, "xfw_switch_on")).booleanValue()) {
            sf.a.a("push_flow_xfw", "xfw switch off");
            sf.a.a("push_flow_xfw", b() + " xfw switch disable, return");
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (!(InstrumentAPI.support(iSurgeon2, "171984129") ? ((Boolean) iSurgeon2.surgeon$dispatch("171984129", new Object[]{this})).booleanValue() : ((Boolean) wf.b.e(bool, "all_scenes_switch")).booleanValue())) {
            rg.b.j(b());
            sf.a.a("push_flow_xfw", b() + " scene main switch disable, return");
            return;
        }
        if (!f()) {
            rg.b.i(b());
            sf.a.a("push_flow_xfw", b() + " self switch disable, return");
            return;
        }
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "499810191")) {
            zA = ((Boolean) iSurgeon3.surgeon$dispatch("499810191", new Object[]{this})).booleanValue();
        } else {
            zA = e() ? new z(com.aidc.immortal.a.f6247a).a() : true;
        }
        if (!zA) {
            rg.b.g(b());
            sf.a.a("push_flow_xfw", b() + " notification switch disable, return");
            return;
        }
        ISurgeon iSurgeon4 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon4, "1755872832")) {
            zBooleanValue = ((Boolean) iSurgeon4.surgeon$dispatch("1755872832", new Object[]{this})).booleanValue();
        } else {
            long jLongValue = ((Long) wf.b.e(7200000L, "xfw_show_interval")).longValue();
            if (jLongValue >= 0) {
                long jB = xf.a.b();
                if (!DateUtils.isToday(jB) || System.currentTimeMillis() - jB >= jLongValue) {
                    zBooleanValue = false;
                } else {
                    zBooleanValue = true;
                }
            } else {
                zBooleanValue = true;
            }
        }
        if (zBooleanValue) {
            rg.b.k(b());
            sf.a.a("push_flow_xfw", b() + " trigger time interval fail, return");
            return;
        }
        ISurgeon iSurgeon5 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon5, "248417203")) {
            zBooleanValue2 = ((Boolean) iSurgeon5.surgeon$dispatch("248417203", new Object[]{this})).booleanValue();
        } else {
            int iIntValue = ((Integer) wf.b.e(1, "xfw_daily_display_count")).intValue();
            if (iIntValue >= 0) {
                if ((DateUtils.isToday(xf.a.b()) ? xf.a.a("push_xfw_all_display_count_today") : 0) >= iIntValue) {
                    zBooleanValue2 = true;
                }
            }
        }
        if (!zBooleanValue2) {
            uf.a.a(new RunnableC0074a());
            return;
        }
        rg.b.f(b());
        sf.a.a("push_flow_xfw", b() + " trigger play count fail, return");
    }
}
