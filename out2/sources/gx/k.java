package gx;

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
public final class k implements i {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final a a = new a();

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public static final j a(GdmBaseException gdmBaseException) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1653123922") ? (j) iSurgeon.surgeon$dispatch("-1653123922", new Object[]{k.a, gdmBaseException}) : new j(-1, gdmBaseException.getMessage(), gdmBaseException.getClass().getSimpleName());
        }

        public static final j b(GdmServerStatusException gdmServerStatusException) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "2131816682") ? (j) iSurgeon.surgeon$dispatch("2131816682", new Object[]{k.a, gdmServerStatusException}) : new j(gdmServerStatusException.code, gdmServerStatusException.getMessage(), gdmServerStatusException.getClass().getSimpleName());
        }

        public static final j c(Exception exc) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1193027705") ? (j) iSurgeon.surgeon$dispatch("1193027705", new Object[]{k.a, exc}) : new j(-1, exc.getMessage(), exc.getClass().getSimpleName());
        }
    }

    @Override // gx.i
    public final void a(@NotNull f fVar, @NotNull d dVar) {
        com.alibaba.aliexpress.gundam.ocean.netscene.d dVar2;
        ec.l lVar;
        String str = InitSecurityBridge.BLANK_STRING;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "459184325")) {
            iSurgeon.surgeon$dispatch("459184325", new Object[]{this, fVar, dVar});
            return;
        }
        kotlin.jvm.internal.i.f(fVar, "request");
        l lVar2 = new l(fVar.b(), fVar.b(), fVar.e(), NetType.POST);
        lVar2.setBizId("CategoryList");
        lVar2.setEnableThreadSwitchOpt(true);
        for (Map.Entry<String, String> entry : fVar.d().entrySet()) {
            lVar2.putRequest(entry.getKey(), entry.getValue());
        }
        if (GdmNetConfig.e().l()) {
            com.alibaba.aliexpress.gundam.ocean.netscene.i.b().onPreExecute(lVar2);
        }
        try {
            Object objB = oc.b.a.a().b(lVar2);
            try {
                com.alibaba.aliexpress.gundam.ocean.netscene.b bVar = ((com.alibaba.aliexpress.gundam.ocean.netscene.e) lVar2).rr;
                String str2 = (bVar == null || (dVar2 = bVar.b) == null || (lVar = dVar2.b) == null) ? null : lVar.n;
                if (str2 != null) {
                    str = str2;
                }
            } catch (Exception unused) {
            }
            if (objB instanceof JSONObject) {
                kotlin.jvm.internal.i.e(objB, "resultObject");
                dVar.c(new g.b((JSONObject) objB, str));
            } else {
                if (!(objB instanceof String)) {
                    dVar.c(new g.a(new j(-1, "unknown response type", objB != null ? objB.getClass().getSimpleName() : null)));
                    return;
                }
                JSONObject object = JSON.parseObject((String) objB);
                if (object != null) {
                    dVar.c(new g.b(object, str));
                } else {
                    dVar.c(new g.a(new j(-1, "response parse failed", null)));
                }
            }
        } catch (GdmServerStatusException e) {
            dVar.c(new g.a(a.b(e)));
        } catch (Exception e2) {
            dVar.c(new g.a(a.c(e2)));
        } catch (GdmBaseException e3) {
            dVar.c(new g.a(a.a(e3)));
        }
    }
}
