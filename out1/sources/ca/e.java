package ca;

import androidx.annotation.NonNull;
import com.alibaba.aliexpress.android.search.core.net.bean.error.NetError;
import com.alibaba.aliexpress.gundam.init.GdmNetConfig;
import com.alibaba.aliexpress.gundam.ocean.exception.GdmBaseException;
import com.alibaba.aliexpress.gundam.ocean.mtop.stream.response.GdmMtopStreamResponse;
import com.alibaba.aliexpress.gundam.ocean.netscene.GdmOceanNetScene;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.common.util.TimeTracer;
import com.aliexpress.service.utils.x;
import ec.l;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class e extends g {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static void e(e eVar, h hVar, va0.c cVar, GdmMtopStreamResponse gdmMtopStreamResponse, aa.a aVar) {
        eVar.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "19729214")) {
            iSurgeon.surgeon$dispatch("19729214", new Object[]{eVar, hVar, cVar, gdmMtopStreamResponse, aVar});
            return;
        }
        l lVar = gdmMtopStreamResponse.statisticData;
        if (lVar != null) {
            try {
                com.alibaba.aliexpress.gundam.ocean.netscene.c cVar2 = cVar.rr.f7836a;
                if (cVar2 == null || !"999".equals(cVar2.a("appId"))) {
                    return;
                }
                aVar.c(lVar);
            } catch (Exception e10) {
                com.aliexpress.service.utils.l.b("AEMtopAdapterV2", "onError", e10, new Object[0]);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v0, types: [ca.f, com.alibaba.aliexpress.gundam.ocean.netscene.GdmOceanNetScene, com.alibaba.aliexpress.gundam.ocean.netscene.e, va0.c] */
    @Override // ca.g
    public final void c(@NonNull h hVar, da.a aVar) {
        va0.c dVar;
        Exception exc;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1790870145")) {
            iSurgeon.surgeon$dispatch("1790870145", new Object[]{this, hVar, aVar});
            return;
        }
        aa.a aVar2 = new aa.a(hVar, null);
        TimeTracer.TimeRecord timeRecordA = TimeTracer.a("AEMtopAdapter");
        if (h(hVar)) {
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "-1988324605")) {
                iSurgeon2.surgeon$dispatch("-1988324605", new Object[]{this, hVar, aVar, aVar2});
            } else {
                ISurgeon iSurgeon3 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon3, "54697333")) {
                    dVar = (f) iSurgeon3.surgeon$dispatch("54697333", new Object[]{this, hVar});
                } else {
                    h.a aVar3 = hVar.f4505a;
                    String str = aVar3.f4696c;
                    String str2 = aVar3.f4694a;
                    String str3 = aVar3.f4695b;
                    kotlin.jvm.internal.i.f(str, "apiTag");
                    kotlin.jvm.internal.i.f(str2, "apiName");
                    kotlin.jvm.internal.i.f(str3, "apiVersion");
                    dVar = new d(str, str2, str3, "POST");
                    dVar.setStreamCallbackThreadType(GdmOceanNetScene.MtopStreamCallbackThreadType.ASYNC_HANDLER_THREAD);
                }
                ?? r10 = dVar;
                f(hVar, r10);
                r10.setStreamModeSocketTimeout(15000, 15000);
                HashMap map = hVar.f4506b;
                if (map != null) {
                    for (String str4 : map.keySet()) {
                        r10.putRequest(str4, (String) hVar.f4506b.get(str4));
                    }
                }
                try {
                    if (GdmNetConfig.e().l()) {
                        try {
                            com.alibaba.aliexpress.gundam.ocean.netscene.i.b().onPreExecute(r10);
                        } catch (Exception e10) {
                            exc = e10;
                            new ba.d().k(new NetError(2, g(null, exc), exc));
                        }
                    }
                    try {
                        r10.asyncStreamModeRequest(new c(this, hVar, r10, aVar2, aVar));
                    } catch (Exception e11) {
                        e = e11;
                        exc = e;
                        new ba.d().k(new NetError(2, g(null, exc), exc));
                    }
                } catch (Exception e12) {
                    e = e12;
                }
            }
        }
        TimeTracer.b(timeRecordA);
    }

    @Override // ca.g, ba.b
    @NonNull
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public final ba.d a(@NonNull h hVar, ea.a aVar) {
        va0.b iVar;
        ba.d dVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-644957082")) {
            return (ba.d) iSurgeon.surgeon$dispatch("-644957082", new Object[]{this, hVar, aVar});
        }
        aa.a aVar2 = new aa.a(hVar, aVar);
        TimeTracer.TimeRecord timeRecordA = TimeTracer.a("AEMtopAdapter");
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-838670059")) {
            dVar = (ba.d) iSurgeon2.surgeon$dispatch("-838670059", new Object[]{this, hVar, aVar2});
        } else {
            if (x.a((CharSequence) hVar.f4506b.get("appId"), "999") || x.a((CharSequence) hVar.f4506b.get("appId"), "35917") || x.a((CharSequence) hVar.f4506b.get("appId"), "16881")) {
                h.a aVar3 = hVar.f4505a;
                iVar = new i(aVar3.f4696c, aVar3.f4694a, aVar3.f4695b, "POST");
            } else {
                h.a aVar4 = hVar.f4505a;
                iVar = new a(aVar4.f4696c, aVar4.f4694a, aVar4.f4695b, "POST");
            }
            if (x.a((CharSequence) hVar.f4506b.get("appId"), "31908") || x.a((CharSequence) hVar.f4506b.get("appId"), "35141") || x.a((CharSequence) hVar.f4506b.get("appId"), "999") || x.a((CharSequence) hVar.f4506b.get("appId"), "35917") || x.a((CharSequence) hVar.f4506b.get("appId"), "16881")) {
                iVar.setEnableThreadSwitchOpt(true);
            }
            f(hVar, iVar);
            ISurgeon iSurgeon3 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon3, "-977741080")) {
                iSurgeon3.surgeon$dispatch("-977741080", new Object[]{this, iVar});
            }
            HashMap map = hVar.f4506b;
            if (map != null) {
                for (String str : map.keySet()) {
                    iVar.putRequest(str, (String) hVar.f4506b.get(str));
                }
            }
            ba.d dVar2 = new ba.d();
            try {
                if (GdmNetConfig.e().l()) {
                    com.alibaba.aliexpress.gundam.ocean.netscene.i.b().onPreExecute(iVar);
                }
                Object objB = oc.b.a.a().b(iVar);
                i(dVar2, hVar, iVar);
                j(dVar2, iVar, aVar2);
                if (objB instanceof String) {
                    dVar2.j(((String) objB).getBytes());
                } else if (objB instanceof JSONObject) {
                    dVar2.l((JSONObject) objB);
                } else {
                    dVar2.k(new NetError(6, g(iVar, null)));
                }
                if (GdmNetConfig.e().l()) {
                    hc.c cVar = new hc.c();
                    cVar.g(objB);
                    cVar.h(iVar.getResponseHeader());
                    com.alibaba.aliexpress.gundam.ocean.netscene.i.b().onPostExecute((com.alibaba.aliexpress.gundam.ocean.netscene.e) iVar, (Object) cVar);
                }
            } catch (GdmBaseException e10) {
                dVar2.k(new NetError(6, g(null, e10), e10));
            } catch (Exception e11) {
                dVar2.k(new NetError(2, g(null, e11), e11));
            }
            dVar2.m(System.currentTimeMillis());
            dVar = dVar2;
        }
        TimeTracer.b(timeRecordA);
        return dVar;
    }

    public final void f(h hVar, GdmOceanNetScene gdmOceanNetScene) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "610121208")) {
            iSurgeon.surgeon$dispatch("610121208", new Object[]{this, hVar, gdmOceanNetScene});
        } else if (gdmOceanNetScene != null && h(hVar)) {
            gdmOceanNetScene.setBizId("ProductList");
        }
    }

    public final String g(GdmOceanNetScene gdmOceanNetScene, Exception exc) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1897586874")) {
            return (String) iSurgeon.surgeon$dispatch("-1897586874", new Object[]{this, gdmOceanNetScene, exc});
        }
        if (gdmOceanNetScene == null || gdmOceanNetScene.getMtopResponse() == null || gdmOceanNetScene.getMtopResponse().getRetMsg() == null) {
            return exc != null ? exc.getMessage() : "parseUnknown";
        }
        return gdmOceanNetScene.getMtopResponse().getRetMsg();
    }

    public final boolean h(h hVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1814673224")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1814673224", new Object[]{this, hVar})).booleanValue();
        }
        HashMap map = hVar.f4506b;
        String str = map != null ? (String) map.get("appId") : null;
        return x.a(hVar.f4505a.f4694a, "mtop.relationrecommend.aliexpressrecommend.recommend") && (x.a(str, "999") || x.a(str, "16881"));
    }

    public final void i(ba.d dVar, h hVar, GdmOceanNetScene gdmOceanNetScene) {
        com.alibaba.aliexpress.gundam.ocean.netscene.b bVar;
        com.alibaba.aliexpress.gundam.ocean.netscene.d dVar2;
        l lVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1539430951")) {
            iSurgeon.surgeon$dispatch("1539430951", new Object[]{this, dVar, hVar, gdmOceanNetScene});
            return;
        }
        try {
            if (!h(hVar) || (bVar = gdmOceanNetScene.rr) == null || (dVar2 = bVar.f7837b) == null || (lVar = dVar2.f7841b) == null) {
                return;
            }
            dVar.p(lVar.f13161n);
        } catch (Throwable unused) {
        }
    }

    public final void j(ba.d dVar, GdmOceanNetScene gdmOceanNetScene, aa.a aVar) {
        com.alibaba.aliexpress.gundam.ocean.netscene.d dVar2;
        l lVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1129832193")) {
            iSurgeon.surgeon$dispatch("1129832193", new Object[]{this, dVar, gdmOceanNetScene, aVar});
            return;
        }
        com.alibaba.aliexpress.gundam.ocean.netscene.b bVar = gdmOceanNetScene.rr;
        if (bVar == null || (dVar2 = bVar.f7837b) == null || (lVar = dVar2.f7841b) == null) {
            return;
        }
        try {
            com.alibaba.aliexpress.gundam.ocean.netscene.c cVar = bVar.f7836a;
            if (cVar != null) {
                String strA = cVar.a("appId");
                if ("999".equals(strA)) {
                    aVar.b(lVar);
                    dVar.o(Long.valueOf(aVar.h()));
                    dVar.n(Long.valueOf(aVar.g()));
                } else if ("35917".equals(strA)) {
                    r9.b.f15631a.b(lVar);
                    r9.a.f15626a.a(lVar);
                } else if ("19587".equals(strA)) {
                    gd0.e.a.a().a((aVar.f() == null || aVar.f().f13089a == null) ? "ImageSearch_ProductList" : aVar.f().f13089a, lVar);
                } else if ("668".equals(strA)) {
                    aVar.a(lVar);
                } else if ("35917".equals(strA)) {
                    r9.a.f15626a.a(lVar);
                }
            }
        } catch (Exception e10) {
            com.aliexpress.service.utils.l.b("AEMtopAdapterV2", "onError", e10, new Object[0]);
        }
    }
}
