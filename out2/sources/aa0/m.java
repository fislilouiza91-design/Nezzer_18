package aa0;

import aa0.m;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.AEApp;
import com.aliexpress.app.optimize.startup.abtest.StartupAB;
import com.aliexpress.module.launcher.BaseInitApplication;
import com.aliexpress.service.app.BaseApplication;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import l2.a;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class m {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static void a(Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1063612301")) {
            iSurgeon.surgeon$dispatch("1063612301", new Object[]{context});
            return;
        }
        boolean zP = StartupAB.G().P();
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1957246440")) {
            iSurgeon2.surgeon$dispatch("-1957246440", new Object[]{context, Boolean.valueOf(zP)});
            return;
        }
        System.out.println("FeatureManagerPrefetchInit, prefetchFeatures, isAsync: " + zP);
        if (zP) {
            ((com.alibaba.arch.e) hh0.a.a()).b.execute(new l(context));
        } else {
            e(context);
        }
    }

    public static void b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-699293492")) {
            iSurgeon.surgeon$dispatch("-699293492", new Object[0]);
            return;
        }
        AEApp aEApp = com.aidc.immortal.a.a;
        if (androidx.fragment.app.g0.b(aEApp)) {
            aEApp.registerApplicationCallbacks(new k(aEApp));
        }
    }

    public static void c(BaseInitApplication baseInitApplication) {
        boolean zK;
        boolean z = false;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2002008200")) {
            iSurgeon.surgeon$dispatch("-2002008200", new Object[]{baseInitApplication});
            return;
        }
        if (baseInitApplication == null) {
            baseInitApplication = com.aidc.immortal.a.a;
        }
        if (com.aliexpress.service.utils.u.a(baseInitApplication) && dh0.a.a()) {
            com.alibaba.aliexpress.featuremanager.p pVarH = com.alibaba.aliexpress.featuremanager.p.h(baseInitApplication);
            pVarH.a(new g(pVarH));
            pVarH.a(new h(pVarH));
            pVarH.a(new i(pVarH));
            pVarH.a(new j(pVarH));
            try {
                zK = com.alibaba.aliexpress.featuremanager.p.h(baseInitApplication).k("ucSo");
            } catch (RuntimeException e) {
                e.printStackTrace();
                z = true;
                zK = false;
            }
            if (z) {
                System.err.println("FeatureManagerPrefetchInit, init hasException true, just return");
                ke.i.u("AE_FMPI_isFeatureInstalled_hasException", (Map) null);
                return;
            }
            System.out.println("FeatureManagerPrefetchInit, init, ucSoInstalled: " + zK);
            if (zK) {
                l2.a.b(baseInitApplication).c(new BroadcastReceiver() { // from class: com.aliexpress.app.optimize.startup.polymer.FeatureManagerPrefetchInit$6
                    private static transient /* synthetic */ ISurgeon $surgeonFlag;

                    @Override // android.content.BroadcastReceiver
                    public void onReceive(Context context, Intent intent) {
                        ISurgeon iSurgeon2 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon2, "-2039645043")) {
                            iSurgeon2.surgeon$dispatch("-2039645043", new Object[]{this, context, intent});
                            return;
                        }
                        System.out.println("FeatureManagerPrefetchInit, init, onReceive ACTION_ON_BOOT_FINISHED");
                        a.b(context).e(this);
                        m.a(context);
                    }
                }, new IntentFilter("AELauncherStageEvent_onBootFinished"));
                return;
            }
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("DynamicUCManager_on_uc_7z_lib_extract_finish");
            intentFilter.addAction("DynamicUCManager_on_uc_7z_lib_extract_failed");
            intentFilter.addAction("DynamicUCManager_on_uc_aab_install_failed");
            l2.a.b(baseInitApplication).c(new BroadcastReceiver() { // from class: com.aliexpress.app.optimize.startup.polymer.FeatureManagerPrefetchInit$5
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                @Override // android.content.BroadcastReceiver
                public void onReceive(Context context, Intent intent) {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "135035054")) {
                        iSurgeon2.surgeon$dispatch("135035054", new Object[]{this, context, intent});
                        return;
                    }
                    String action = intent != null ? intent.getAction() : "EMPTY";
                    System.out.println("FeatureManagerPrefetchInit, init, onReceive action: " + action);
                    a.b(context).e(this);
                    m.a(context);
                    if ("DynamicUCManager_on_uc_aab_install_failed".equals(action)) {
                        m.b();
                    }
                }
            }, intentFilter);
        }
    }

    public static void d(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1427408098")) {
            iSurgeon.surgeon$dispatch("-1427408098", new Object[]{str});
        } else {
            ob0.a.b.a(com.aidc.immortal.a.a);
        }
    }

    public static void e(Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-313648137")) {
            iSurgeon.surgeon$dispatch("-313648137", new Object[]{context});
            return;
        }
        if (!BaseApplication.hasOpenActivity()) {
            System.err.println("FeatureManagerPrefetchInit, prefetchFeatures, hasOpenActivity false, do nothing");
            return;
        }
        d("prefetchFeatures");
        System.out.println("FeatureManagerPrefetchInit, invoke prefetchFeatures");
        com.alibaba.aliexpress.featuremanager.p pVarH = com.alibaba.aliexpress.featuremanager.p.h(context);
        List list = com.alibaba.aliexpress.featuremanager.j.a;
        Set setE = pVarH.g().e();
        ArrayList arrayList = new ArrayList();
        for (String str : com.alibaba.aliexpress.featuremanager.j.b(setE)) {
            com.alibaba.aliexpress.featuremanager.s.b bVar = new com.alibaba.aliexpress.featuremanager.s.b();
            bVar.d = "prefetch";
            bVar.a(str);
            bVar.c = new com.alibaba.aliexpress.featuremanager.i(str);
            arrayList.add(new com.alibaba.aliexpress.featuremanager.s(bVar));
        }
        pVarH.h.addAll(arrayList);
        pVarH.c();
    }
}
