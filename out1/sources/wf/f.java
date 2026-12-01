package wf;

import android.text.TextUtils;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.module.cart.anc.engine.n;
import com.aliexpress.service.utils.u;
import sf.i;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class f {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f16807a = false;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final f f16808a = new f();
    }

    public static f a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1141944272") ? (f) iSurgeon.surgeon$dispatch("-1141944272", new Object[0]) : a.f16808a;
    }

    public final void b(k61.c cVar, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1039692362")) {
            iSurgeon.surgeon$dispatch("-1039692362", new Object[]{this, cVar, str});
            return;
        }
        if (str == null) {
            return;
        }
        ph.e.j("push_flow_SafeSwitch", "safe switch orange onConfigUpdate, safeSwitch = ".concat(str));
        Boolean bool = Boolean.TRUE;
        if (!TextUtils.equals(str, bool.toString())) {
            b.h(Boolean.FALSE.toString());
            ib0.a.c().u("push_safe_switch", false);
            return;
        }
        ib0.a.c().u("push_safe_switch", true);
        b.h(bool.toString());
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-219623329")) {
            iSurgeon2.surgeon$dispatch("-219623329", new Object[]{this, cVar});
            return;
        }
        try {
            if (this.f16807a) {
                return;
            }
            this.f16807a = true;
            i.b();
        } catch (Throwable th2) {
            eu0.i.b("SafeSwitch_runTaskOnce", th2);
            th2.printStackTrace();
        }
    }

    public final void c(k61.c cVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1450254198")) {
            iSurgeon.surgeon$dispatch("1450254198", new Object[]{this, cVar});
        } else if (u.a(com.aidc.immortal.a.f6247a)) {
            b(cVar, zg0.a.a("push_config", "push_safe_switch", new n(this, cVar)));
        }
    }
}
