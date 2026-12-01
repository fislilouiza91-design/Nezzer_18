package uh;

import com.alibaba.android.prefetchx.PFException;
import com.alibaba.android.prefetchx.core.data.SupportH5;
import com.alibaba.android.prefetchx.core.data.h;
import com.taobao.weaver.prefetch.WMLPrefetch;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class e implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ f f16518a;

    public e(f fVar) {
        this.f16518a = fVar;
    }

    /* JADX WARN: Code duplicated, block: B:39:0x0131  */
    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        boolean z10;
        boolean z11 = false;
        f fVar = this.f16518a;
        try {
            Class.forName("com.taobao.weex.WXSDKManager");
            f.f16520i = Boolean.TRUE;
            a.a("weex in this app.");
        } catch (ClassNotFoundException unused) {
            f.f16520i = Boolean.FALSE;
            a.a("weex NOT in this app.");
        } catch (NoClassDefFoundError unused2) {
            f.f16520i = Boolean.FALSE;
            a.a("weex NOT in this app. by NoClassDefFoundError");
        } catch (Throwable unused3) {
            f.f16520i = Boolean.FALSE;
            a.a("weex NOT in this app. by Throwable");
        }
        if (f.f16521j == null || !f.f16521j.f16528g) {
            a.c(new Throwable[0]);
            throw new PFException("not inited");
        }
        a.a("start to prepare PrefetchX. feature:", 30, " , support:", 1051710L);
        if (!fVar.f16526e) {
            com.alibaba.android.prefetchx.core.data.c cVarC = com.alibaba.android.prefetchx.core.data.c.c();
            cVarC.f9163a = new xh.a();
            cVarC.f9164b = new xh.f();
            g gVar = f.a().f16525d;
            com.alibaba.android.prefetchx.core.data.a aVar = new com.alibaba.android.prefetchx.core.data.a(cVarC);
            cVarC.f9167e.getClass();
            gVar.b(wh.b.b("data_init_mtop_config_delay", 10.0d).intValue() * 1000, aVar);
            com.alibaba.android.prefetchx.core.data.g gVarA = com.alibaba.android.prefetchx.core.data.g.a();
            cVarC.f9165c = gVarA;
            if (gVarA == null) {
                a.c(new Throwable[0]);
            }
            Boolean bool = f.f16520i;
            if (!(bool != null ? bool.booleanValue() : false)) {
                a.c(new Throwable[0]);
            }
            WMLPrefetch.getInstance().registerHandler(new h());
            z0.d.c().a(new SupportH5());
            fVar.f16526e = true;
        }
        try {
            g7.c.d dVarE = g7.c.e.f13577a.e();
            z10 = dVarE != null && dVarE.f13573a == 2;
        } catch (Throwable unused4) {
        }
        if (z10) {
            fVar.f16524c.f16815b.getClass();
            if (wh.b.a("jsmodule_run_on_low_devices", true)) {
                z11 = true;
            } else {
                HashMap map = new HashMap(2);
                try {
                    g7.c.d dVarE2 = g7.c.e.f13577a.e();
                    if (dVarE2 != null) {
                        map.put("deviceLevel", Integer.valueOf(dVarE2.f13573a));
                        map.put("runtimeLevel", Integer.valueOf(dVarE2.f13576d));
                    }
                } catch (Throwable unused5) {
                }
                c.a("-50010", "not run on low devices", map);
            }
        } else {
            z11 = true;
        }
        if (fVar.f16527f || !z11) {
            return;
        }
        if (com.alibaba.android.prefetchx.core.jsmodule.d.f9202k == null) {
            synchronized (com.alibaba.android.prefetchx.core.jsmodule.d.class) {
                try {
                    if (com.alibaba.android.prefetchx.core.jsmodule.d.f9202k == null) {
                        com.alibaba.android.prefetchx.core.jsmodule.d.f9202k = new com.alibaba.android.prefetchx.core.jsmodule.d();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        fVar.f16527f = true;
    }
}
