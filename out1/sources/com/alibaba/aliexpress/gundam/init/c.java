package com.alibaba.aliexpress.gundam.init;

import android.content.Context;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.service.utils.t;
import com.aliexpress.service.utils.x;
import mtopsdk.common.util.TBSdkLog;
import mtopsdk.mtop.intf.Mtop;
import mtopsdk.mtop.intf.e;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public String f7766a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public String f7767b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public String f7768c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public boolean f7769d;

        public final a a(String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1504919330")) {
                return (a) iSurgeon.surgeon$dispatch("1504919330", new Object[]{this, str});
            }
            this.f7766a = str;
            return this;
        }

        public final void b(String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-774167927")) {
            } else {
                this.f7767b = str;
            }
        }

        public final a c(boolean z10) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-312005965")) {
                return (a) iSurgeon.surgeon$dispatch("-312005965", new Object[]{this, Boolean.valueOf(z10)});
            }
            this.f7769d = z10;
            return this;
        }

        public final a d(String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "605667493")) {
                return (a) iSurgeon.surgeon$dispatch("605667493", new Object[]{this, str});
            }
            this.f7768c = str;
            return this;
        }
    }

    public static void a(a aVar, Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "807441314")) {
            iSurgeon.surgeon$dispatch("807441314", new Object[]{aVar, context});
            return;
        }
        if (t.a) {
            e.b("SSR", aVar.f7766a);
        }
        int[] iArr = GdmNetConfig.f7723o;
        e.c(iArr[0], iArr[1], "SSR");
        e.d("SSR", aVar.f7767b);
        e.f("SSR");
        e.e("SSR", new d4.a());
        Mtop mtopInstance = Mtop.instance("SSR", context, aVar.f7768c);
        String strC = ne.a.c(context);
        if (strC != null) {
            mtopInstance.d.getClass();
            mtopsdk.xstate.b.f(mtopInstance.c, "deviceId", strC);
        } else {
            mtopInstance.getClass();
        }
        String str = aVar.f7768c;
        if (str != null) {
            mtopInstance.d.k = str;
            mtopsdk.xstate.b.f(mtopInstance.c, "ttid", str);
            vx1.c cVar = mtopInstance.d.t;
            if (cVar != null) {
                cVar.a(str);
            }
        }
        if (aVar.f7769d) {
            TBSdkLog.a = true;
        }
    }

    public static void b(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-80179780")) {
            iSurgeon.surgeon$dispatch("-80179780", new Object[]{str});
            return;
        }
        try {
            tx1.a aVarA = e.a("SSR");
            if (aVarA != null) {
                aVarA.y.put("x-bx-version", str);
            }
        } catch (Throwable unused) {
        }
    }

    public static void c(Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1326196168")) {
            iSurgeon.surgeon$dispatch("-1326196168", new Object[]{context});
        } else {
            try {
                Mtop.instance("SSR", context).k();
            } catch (Throwable unused) {
            }
        }
    }

    public static void d(Context context, String str, String str2, String str3) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1014988430")) {
            iSurgeon.surgeon$dispatch("1014988430", new Object[]{context, str, str2, str3});
            return;
        }
        try {
            Mtop mtopInstance = Mtop.instance("SSR", context);
            if (x.a(str, mtopInstance.h((String) null))) {
                return;
            }
            mtopInstance.l((String) null, str, str2, (String) null);
        } catch (Throwable unused) {
        }
    }
}
