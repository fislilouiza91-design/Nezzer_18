package com.aliexpress.android.countryregion.sdk;

import android.util.Pair;
import androidx.annotation.NonNull;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.service.utils.l;
import java.util.HashMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicReference;
import za0.e;
import za0.k;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public static g20.a d;
    public final AtomicReference<String> a = new AtomicReference<>(null);
    public final HashMap b;
    public final ConcurrentHashMap c;

    /* JADX INFO: renamed from: com.aliexpress.android.countryregion.sdk.a$a, reason: collision with other inner class name */
    public static class C0051a {
        public static final a a = new a();
    }

    public a() {
        HashMap map = new HashMap();
        this.b = map;
        this.c = new ConcurrentHashMap();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1794368930")) {
            iSurgeon.surgeon$dispatch("-1794368930", new Object[]{this});
            return;
        }
        map.put("es", new g20.a("SPAIN", "spain", "com.aliexpress.android.spain.SpainEntryApplication"));
        map.put("kr", new g20.a("KOREA", "korea", "com.aliexpress.android.korea.impl.KoreaEntryApplication"));
        map.put("sa", new g20.a("MIDDLE_EAST", "middleeast", "com.aliexpress.android.middleeast.impl.MiddleEastEntryApplication"));
        map.put("ae", new g20.a("MIDDLE_EAST", "middleeast", "com.aliexpress.android.middleeast.impl.MiddleEastEntryApplication"));
        map.put("om", new g20.a("MIDDLE_EAST", "middleeast", "com.aliexpress.android.middleeast.impl.MiddleEastEntryApplication"));
        map.put("kw", new g20.a("MIDDLE_EAST", "middleeast", "com.aliexpress.android.middleeast.impl.MiddleEastEntryApplication"));
        map.put("bh", new g20.a("MIDDLE_EAST", "middleeast", "com.aliexpress.android.middleeast.impl.MiddleEastEntryApplication"));
        map.put("qa", new g20.a("MIDDLE_EAST", "middleeast", "com.aliexpress.android.middleeast.impl.MiddleEastEntryApplication"));
    }

    public static a a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-219006039") ? (a) iSurgeon.surgeon$dispatch("-219006039", new Object[0]) : C0051a.a;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0086  */
    @NonNull
    public final g20.a b() {
        g20.a aVarA;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1649198144")) {
            return (g20.a) iSurgeon.surgeon$dispatch("-1649198144", new Object[]{this});
        }
        String lowerCase = ((e) k.d(e.class)).getCountryCode().toLowerCase();
        com.aliexpress.module.launcher.monitor.util.a.c("CountryRegionMgr", "getRegionConfig, countryCode from IMultiCountryEnv: %s", new Object[]{lowerCase});
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1811084662")) {
            return (g20.a) iSurgeon2.surgeon$dispatch("-1811084662", new Object[]{this, lowerCase});
        }
        com.aliexpress.module.launcher.monitor.util.a.c("CountryRegionMgr", "getRegionConfig, countryCode from outside: %s", new Object[]{lowerCase});
        g20.a aVar = d;
        if (aVar != null) {
            return aVar;
        }
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "-999839220")) {
            aVarA = (g20.a) iSurgeon3.surgeon$dispatch("-999839220", new Object[]{this, lowerCase});
        } else {
            if (lowerCase != null) {
                String lowerCase2 = lowerCase.toLowerCase();
                HashMap map = this.b;
                if (map.containsKey(lowerCase2)) {
                    aVarA = (g20.a) map.get(lowerCase2);
                } else {
                    aVarA = null;
                }
            } else {
                aVarA = null;
            }
            if (aVarA == null) {
                aVarA = g20.a.a();
            } else {
                String str = aVarA.a;
                if ("SPAIN".equals(str) && !CountryRegionSwitch.e.c()) {
                    aVarA = g20.a.a();
                } else if ("KOREA".equals(str) && !CountryRegionSwitch.e.d()) {
                    aVarA = g20.a.a();
                } else if ("MIDDLE_EAST".equals(str) && !CountryRegionSwitch.e.e()) {
                    aVarA = g20.a.a();
                }
            }
        }
        d = aVarA;
        return aVarA;
    }

    public final b c(@NonNull g20.a aVar) {
        b bVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2142722007")) {
            return (b) iSurgeon.surgeon$dispatch("2142722007", new Object[]{this, aVar});
        }
        String str = aVar.c;
        ConcurrentHashMap concurrentHashMap = this.c;
        String str2 = aVar.a;
        if (concurrentHashMap.containsKey(str2) && concurrentHashMap.get(str2) != null) {
            return (b) concurrentHashMap.get(str2);
        }
        try {
            IRegionEntryApplication iRegionEntryApplication = (IRegionEntryApplication) Class.forName(str).getClassLoader().loadClass(str).newInstance();
            bVar = new b(iRegionEntryApplication, iRegionEntryApplication.createLaunchTask());
        } catch (ClassNotFoundException | IllegalAccessException | InstantiationException | NullPointerException e) {
            l.b("CountryRegionMgr", "getRegionEntryAppInstance occur error", e, new Object[0]);
            com.aliexpress.module.launcher.monitor.util.a.c("CountryRegionMgr", "getRegionEntryAppInstance occur error: ", new Object[]{e});
            bVar = null;
        }
        if (bVar != null) {
            concurrentHashMap.put(str2, bVar);
        }
        return bVar;
    }

    public final Pair<Boolean, Class<?>> d(@NonNull g20.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1048134721")) {
            return (Pair) iSurgeon.surgeon$dispatch("-1048134721", new Object[]{this, aVar});
        }
        Pair<Boolean, Class<?>> pair = new Pair<>(Boolean.FALSE, null);
        try {
            return new Pair<>(Boolean.TRUE, Class.forName(aVar.c));
        } catch (ClassNotFoundException e) {
            l.b("CountryRegionMgr", "isRegionEntryAppInstalled occur error", e, new Object[0]);
            com.aliexpress.module.launcher.monitor.util.a.c("CountryRegionMgr", "isRegionEntryAppInstalled occur error: ", new Object[]{e});
            return pair;
        }
    }

    public final void e(@NonNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1499907205")) {
            iSurgeon.surgeon$dispatch("1499907205", new Object[]{this, str});
            return;
        }
        AtomicReference<String> atomicReference = this.a;
        com.aliexpress.module.launcher.monitor.util.a.c("CountryRegionMgr", "setCountryCodeForStartup, current countryCode: %s, code: %s", new Object[]{atomicReference.get(), str});
        if (atomicReference.get() != null) {
            atomicReference.set(null);
        }
        while (!atomicReference.compareAndSet(null, str) && atomicReference.get() == null) {
        }
    }
}
