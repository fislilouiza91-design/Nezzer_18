package com.aliexpress.android.aesearch.common.searchbar.repo;

import com.alibaba.aliexpress.gundam.init.GdmNetConfig;
import com.alibaba.aliexpress.gundam.ocean.exception.GdmBaseException;
import com.alibaba.aliexpress.gundam.ocean.exception.GdmServerStatusException;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.common.io.net.akita.net.NetType;
import java.util.Map;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class e implements com.aliexpress.android.aesearch.common.searchbar.repo.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final a a = new a();

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final g a(@NotNull GdmBaseException gdmBaseException) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1057163573") ? (g) iSurgeon.surgeon$dispatch("-1057163573", new Object[]{this, gdmBaseException}) : new g(-1, gdmBaseException.getMessage(), gdmBaseException.getClass().getSimpleName());
        }

        @NotNull
        public final g b(@NotNull GdmServerStatusException gdmServerStatusException) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1007086855") ? (g) iSurgeon.surgeon$dispatch("1007086855", new Object[]{this, gdmServerStatusException}) : new g(gdmServerStatusException.code, gdmServerStatusException.getMessage(), gdmServerStatusException.getClass().getSimpleName());
        }

        @NotNull
        public final g c(@NotNull Exception exc) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "170030530") ? (g) iSurgeon.surgeon$dispatch("170030530", new Object[]{this, exc}) : new g(-1, exc.getMessage(), exc.getClass().getSimpleName());
        }
    }

    @Override // com.aliexpress.android.aesearch.common.searchbar.repo.a
    public final void a(@NotNull p pVar, @NotNull l lVar) {
        com.alibaba.aliexpress.gundam.ocean.netscene.d dVar;
        ec.l lVar2;
        String str = InitSecurityBridge.BLANK_STRING;
        a aVar = a;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2146281953")) {
            iSurgeon.surgeon$dispatch("-2146281953", new Object[]{this, pVar, lVar});
            return;
        }
        kotlin.jvm.internal.i.f(pVar, "request");
        f fVar = new f(pVar.a(), pVar.a(), pVar.c(), NetType.POST);
        fVar.setBizId("AESearchDoorSuggest");
        fVar.setEnableThreadSwitchOpt(true);
        for (Map.Entry<String, String> entry : pVar.b().entrySet()) {
            fVar.putRequest(entry.getKey(), entry.getValue());
        }
        if (GdmNetConfig.e().l()) {
            com.alibaba.aliexpress.gundam.ocean.netscene.i.b().onPreExecute(fVar);
        }
        try {
            Object objB = oc.b.a.a().b(fVar);
            try {
                com.alibaba.aliexpress.gundam.ocean.netscene.b bVar = ((com.alibaba.aliexpress.gundam.ocean.netscene.e) fVar).rr;
                String str2 = (bVar == null || (dVar = bVar.b) == null || (lVar2 = dVar.b) == null) ? null : lVar2.n;
                if (str2 != null) {
                    str = str2;
                }
            } catch (Exception unused) {
            }
            lVar.a(b(objB, str));
        } catch (GdmBaseException e) {
            lVar.a(new j.a(aVar.a(e)));
        } catch (Exception e2) {
            lVar.a(new j.a(aVar.c(e2)));
        } catch (GdmServerStatusException e3) {
            lVar.a(new j.a(aVar.b(e3)));
        }
    }

    public final j b(Object obj, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "935516473")) {
            return (j) iSurgeon.surgeon$dispatch("935516473", new Object[]{this, obj, str});
        }
        if (obj instanceof JSONObject) {
            return new j.b((JSONObject) obj, str);
        }
        if (!(obj instanceof String)) {
            return new j.a(new g(-1, "unknown response type", obj != null ? obj.getClass().getSimpleName() : null));
        }
        JSONObject object = JSON.parseObject((String) obj);
        return object != null ? new j.b(object, str) : new j.a(new g(-1, "response parse failed", null));
    }
}
