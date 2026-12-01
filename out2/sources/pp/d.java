package pp;

import android.net.Uri;
import android.taobao.windvane.extra.jsbridge.WVReporterExtra;
import android.taobao.windvane.jsbridge.WVPluginManager;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.adc.adapter.handler.ResourceRequestHandlerImpl;
import com.aliexpress.adc.cache.upr.UprManager;
import com.aliexpress.adc.config.AdcConfigManager;
import com.aliexpress.adc.manifest.provider.AdcManifestProvider;
import com.aliexpress.adc.sdk.AdcAdapter;
import com.aliexpress.adc.sdk.network.NetWorkStatus;
import com.aliexpress.adc.utils.TaskUtil;
import com.aliexpress.adc.utils.v;
import com.aliexpress.app.AEApp;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.module.launcher.biz.task.q;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Result;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import sr.n;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@SourceDebugExtension({"SMAP\nAdcHighPriorityInit.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AdcHighPriorityInit.kt\ncom/aliexpress/adc/adapter/init/AdcHighPriorityInit\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,225:1\n1855#2,2:226\n*S KotlinDebug\n*F\n+ 1 AdcHighPriorityInit.kt\ncom/aliexpress/adc/adapter/init/AdcHighPriorityInit\n*L\n137#1:226,2\n*E\n"})
public final class d {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final d a = new d();

    @NotNull
    public static final AtomicBoolean b = new AtomicBoolean(false);
    public static boolean c;

    public static final class a implements dr.c {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Override // dr.c
        public final void a(@NotNull Uri uri) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1046187588")) {
                iSurgeon.surgeon$dispatch("-1046187588", new Object[]{this, uri});
            } else {
                kotlin.jvm.internal.i.f(uri, "uri");
                qp.a.a.d(uri);
            }
        }

        @Override // dr.c
        public final boolean b(@NotNull Uri uri) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1459430004")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("1459430004", new Object[]{this, uri})).booleanValue();
            }
            kotlin.jvm.internal.i.f(uri, "uri");
            com.aliexpress.adc.adapter.prerender.f fVar = com.aliexpress.adc.adapter.prerender.f.a;
            String string = uri.toString();
            kotlin.jvm.internal.i.e(string, "uri.toString()");
            return fVar.e(string);
        }
    }

    public static final class b implements cr.d.a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final /* synthetic */ pp.b a;

        public b(pp.b bVar) {
            this.a = bVar;
        }

        @Override // cr.d.a
        public final void a(boolean z) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1551926098")) {
                iSurgeon.surgeon$dispatch("1551926098", new Object[]{this, Boolean.valueOf(z)});
                return;
            }
            com.aliexpress.adc.utils.d.A("delayInit task:" + z);
            TaskUtil.h(this.a, "Adc#Upr");
        }
    }

    public static void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1428075663")) {
            iSurgeon.surgeon$dispatch("-1428075663", new Object[0]);
        } else {
            UprManager.a.l();
        }
    }

    public static void b(ArrayList arrayList) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1984276097")) {
            iSurgeon.surgeon$dispatch("-1984276097", new Object[]{arrayList});
            return;
        }
        ir.d.c();
        AdcManifestProvider.a.init();
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1504822298")) {
            iSurgeon2.surgeon$dispatch("-1504822298", new Object[]{a});
        } else if (com.aliexpress.adc.config.e.d.x()) {
            cr.d.a.d(new e());
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((Runnable) it.next()).run();
        }
        if (AdcConfigManager.a.e("enable_init_upr_io", true)) {
            UprManager.a.k();
        }
    }

    public static void c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1428045872")) {
            iSurgeon.surgeon$dispatch("-1428045872", new Object[0]);
        } else {
            com.aliexpress.adc.cache.f.a.e();
            com.aliexpress.adc.cache.l.a.c();
        }
    }

    public static void d() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-334083233")) {
            iSurgeon.surgeon$dispatch("-334083233", new Object[0]);
        } else {
            k.a.b();
        }
    }

    public static void e() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1428105454")) {
            iSurgeon.surgeon$dispatch("-1428105454", new Object[0]);
        } else {
            n.a.d();
        }
    }

    public final void f() {
        boolean zBooleanValue;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1817189760")) {
            iSurgeon.surgeon$dispatch("-1817189760", new Object[]{this});
            return;
        }
        AtomicBoolean atomicBoolean = b;
        if (atomicBoolean.get()) {
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1452329759")) {
            iSurgeon2.surgeon$dispatch("-1452329759", new Object[]{this});
        } else if (!ir.c.d()) {
            Long lA = v.a();
            AEApp aEApp = com.aidc.immortal.a.a;
            AdcAdapter.a aVarF = new AdcAdapter.a().j(new lp.b()).g(new jp.a()).i(new ResourceRequestHandlerImpl()).l(new m()).f(new ip.b());
            mp.b bVar = new mp.b();
            bVar.a = InitSecurityBridge.BLANK_STRING;
            bVar.b = InitSecurityBridge.BLANK_STRING;
            AdcAdapter adcAdapterA = aVarF.k(bVar).h(new com.aliexpress.adc.adapter.prerender.b()).f(new ip.b()).c(new ip.a()).e(new gp.b()).b(new kp.d()).d(new fp.a()).m(new hp.a()).a();
            StringBuilder sb = new StringBuilder("adc core Init time: ");
            long jCurrentTimeMillis = System.currentTimeMillis();
            kotlin.jvm.internal.i.e(lA, "startTime");
            sb.append(jCurrentTimeMillis - lA.longValue());
            com.aliexpress.adc.utils.d.A(sb.toString());
            ir.c cVar = ir.c.a;
            kotlin.jvm.internal.i.e(aEApp, "context");
            cVar.c(aEApp, adcAdapterA);
        }
        cr.d.a.b();
        ISurgeon iSurgeon3 = $surgeonFlag;
        boolean zSupport = InstrumentAPI.support(iSurgeon3, "2079778218");
        com.aliexpress.adc.utils.m mVar = com.aliexpress.adc.utils.m.a;
        if (zSupport) {
            zBooleanValue = ((Boolean) iSurgeon3.surgeon$dispatch("2079778218", new Object[]{this})).booleanValue();
        } else {
            zBooleanValue = AdcConfigManager.a.e("enable_opt_upr_init_by_device", true) && mVar.c(55);
        }
        c = zBooleanValue;
        try {
            AdcConfigManager.m();
            NetWorkStatus.f(com.aidc.immortal.a.a);
            n.a.c();
            y.a.a().k = AdcConfigManager.a.e("enable_transform_in_thread", false);
            Result.constructor-impl(kotlin.l.a);
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
        }
        ISurgeon iSurgeon4 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon4, "1070943816")) {
            iSurgeon4.surgeon$dispatch("1070943816", new Object[]{this});
        } else {
            try {
                WVPluginManager.registerPlugin("WVBasicReporter", WVReporterExtra.class);
                Result.constructor-impl(kotlin.l.a);
            } catch (Throwable th2) {
                Result.constructor-impl(kotlin.g.a(th2));
            }
        }
        dr.a.a.e(new a());
        pp.a aVar = new pp.a();
        pp.b bVar2 = new pp.b();
        q qVar = new q(2);
        ArrayList arrayList = new ArrayList();
        AdcConfigManager adcConfigManager = AdcConfigManager.a;
        if (mVar.c(adcConfigManager.f(55, "enable_opt_upr_init_by_device"))) {
            arrayList.add(aVar);
            arrayList.add(qVar);
            if (c) {
                cr.d.a.d(new b(bVar2));
            } else {
                arrayList.add(bVar2);
            }
        } else {
            arrayList.add(aVar);
            arrayList.add(bVar2);
            arrayList.add(qVar);
        }
        TaskUtil.h(new com.alibaba.aliexpress.android.search.core.pop.feedback.k(arrayList, 6), "Adc#IO");
        ISurgeon iSurgeon5 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon5, "1638332173")) {
            iSurgeon5.surgeon$dispatch("1638332173", new Object[]{this});
        } else if (adcConfigManager.e("enable_opt_uc_init", true)) {
            TaskUtil.h(new c(), "ucInit");
        }
        atomicBoolean.set(true);
    }
}
