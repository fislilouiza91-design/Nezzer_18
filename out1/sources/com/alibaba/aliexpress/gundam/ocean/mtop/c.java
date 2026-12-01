package com.alibaba.aliexpress.gundam.ocean.mtop;

import android.os.SystemClock;
import com.alibaba.aliexpress.gundam.init.GdmNetConfig;
import com.alibaba.aliexpress.gundam.ocean.GdmHttpItemCache;
import com.alibaba.aliexpress.gundam.ocean.GdmNetworkProtocol;
import com.alibaba.aliexpress.gundam.ocean.netscene.GdmOceanNetScene;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.service.utils.l;
import java.net.URLEncoder;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static volatile c f7813a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final boolean f7814b = dn.a.a;

    public c() {
        new HashMap();
    }

    public static c d() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1823388883")) {
            return (c) iSurgeon.surgeon$dispatch("-1823388883", new Object[0]);
        }
        if (f7813a == null) {
            synchronized (c.class) {
                try {
                    if (f7813a == null) {
                        f7813a = new c();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return f7813a;
    }

    public final Map<String, String> a(GdmOceanNetScene gdmOceanNetScene) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1017410923")) {
            return (Map) iSurgeon.surgeon$dispatch("-1017410923", new Object[]{this, gdmOceanNetScene});
        }
        HashMap map = new HashMap();
        if (GdmNetConfig.e().g() != null) {
            GdmNetConfig.e().g().a(map);
        }
        ec.g extraHeaders = gdmOceanNetScene.getExtraHeaders();
        if (extraHeaders != null) {
            try {
                for (String str : extraHeaders.c()) {
                    map.put(str, extraHeaders.a(str));
                }
            } catch (Exception e10) {
                l.d("Network.mtop", e10, new Object[0]);
            }
        }
        if (com.aidc.immortal.a.f6249c != null) {
            map.put("dia", com.aidc.immortal.a.f6249c);
        }
        try {
            map.put("x-shipto", sc.c.b());
        } catch (Exception unused) {
        }
        try {
            HashMap map2 = new HashMap();
            ic.a.c().d().a(map2);
            StringBuilder sb2 = new StringBuilder(20);
            for (Map.Entry entry : map2.entrySet()) {
                if (entry != null && entry.getKey() != null && entry.getValue() != null) {
                    sb2.append((String) entry.getKey());
                    sb2.append(":");
                    sb2.append((String) entry.getValue());
                    sb2.append(";");
                }
            }
            map.put("x-bext", URLEncoder.encode(sb2.toString(), "UTF-8"));
        } catch (Throwable th2) {
            l.b("HeaderDataBusiness", "set x-bext failed", th2, new Object[0]);
        }
        try {
            if (ic.a.c().e() != null) {
                HashMap map3 = new HashMap();
                ic.a.c().e().a();
                map.putAll(map3);
            }
        } catch (Throwable th3) {
            l.b("HeaderDataBusiness", "set debugHeader failed", th3, new Object[0]);
        }
        return map;
    }

    public final String b(GdmOceanNetScene gdmOceanNetScene, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-765130552")) {
            return (String) iSurgeon.surgeon$dispatch("-765130552", new Object[]{this, gdmOceanNetScene, str});
        }
        try {
            boolean z10 = f7814b;
            long jUptimeMillis = z10 ? SystemClock.uptimeMillis() : 0L;
            String apiName = gdmOceanNetScene.getApiName();
            ec.g.a aVar = new ec.g.a();
            long jUptimeMillis2 = z10 ? SystemClock.uptimeMillis() : 0L;
            kc.a.a(anet.channel.g.d(), str, GdmNetworkProtocol.mtop, aVar);
            if (z10) {
                l.e("HeaderDataBusiness", "addVVHeader cost " + (SystemClock.uptimeMillis() - jUptimeMillis2) + "ms", new Object[0]);
            }
            if (z10 != 0) {
                jUptimeMillis2 = SystemClock.uptimeMillis();
            }
            ec.e.b bVarB = ic.a.c().b();
            if (bVarB != null) {
                bVarB.a(null, null, aVar);
            }
            if (z10 != 0) {
                l.e("HeaderDataBusiness", "interceptHttpHeader cost " + (SystemClock.uptimeMillis() - jUptimeMillis2) + "ms", new Object[0]);
            }
            if (z10 != 0) {
                jUptimeMillis2 = SystemClock.uptimeMillis();
            }
            kc.a.c(com.aidc.immortal.a.f6247a, gdmOceanNetScene, apiName, gdmOceanNetScene.getMtopApiName(), aVar);
            aVar.a("rts", GdmHttpItemCache.c());
            String string = aVar.c().toString();
            if (z10 != 0) {
                l.e("HeaderDataBusiness", "addExtraCommonHeaders cost " + (SystemClock.uptimeMillis() - jUptimeMillis2) + "ms", new Object[0]);
            }
            if (z10) {
                l.e("HeaderDataBusiness", "getHeaderStr cost " + (SystemClock.uptimeMillis() - jUptimeMillis) + "ms", new Object[0]);
            }
            return string;
        } catch (Exception e10) {
            l.d("NetworkHeader", e10, new Object[0]);
            return CodeInputView.EMPTY_TEXT;
        }
    }

    public final String c(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "554983405")) {
            return (String) iSurgeon.surgeon$dispatch("554983405", new Object[]{this, str});
        }
        try {
            boolean z10 = f7814b;
            long jUptimeMillis = z10 ? SystemClock.uptimeMillis() : 0L;
            ec.g.a aVar = new ec.g.a();
            long jUptimeMillis2 = z10 ? SystemClock.uptimeMillis() : 0L;
            kc.a.a(anet.channel.g.d(), str, GdmNetworkProtocol.mtop, aVar);
            if (z10) {
                l.e("HeaderDataBusiness", "addVVHeader cost " + (SystemClock.uptimeMillis() - jUptimeMillis2) + "ms", new Object[0]);
            }
            if (z10) {
                jUptimeMillis2 = SystemClock.uptimeMillis();
            }
            ec.e.b bVarB = ic.a.c().b();
            if (bVarB != null) {
                bVarB.a(null, null, aVar);
            }
            if (z10) {
                l.e("HeaderDataBusiness", "interceptHttpHeader cost " + (SystemClock.uptimeMillis() - jUptimeMillis2) + "ms", new Object[0]);
            }
            if (z10) {
                jUptimeMillis2 = SystemClock.uptimeMillis();
            }
            aVar.a("rts", GdmHttpItemCache.c());
            String string = aVar.c().toString();
            if (z10) {
                l.e("HeaderDataBusiness", "addExtraCommonHeaders cost " + (SystemClock.uptimeMillis() - jUptimeMillis2) + "ms", new Object[0]);
            }
            if (z10) {
                l.e("HeaderDataBusiness", "getHeaderStr cost " + (SystemClock.uptimeMillis() - jUptimeMillis) + "ms", new Object[0]);
            }
            return string;
        } catch (Exception e10) {
            l.d("NetworkHeader", e10, new Object[0]);
            return CodeInputView.EMPTY_TEXT;
        }
    }
}
