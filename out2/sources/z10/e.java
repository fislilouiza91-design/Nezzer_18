package z10;

import com.alibaba.aliexpress.gundam.init.GdmNetConfig;
import com.alibaba.aliexpress.gundam.ocean.exception.GdmBaseException;
import com.alibaba.aliexpress.gundam.ocean.exception.GdmServerStatusException;
import com.alibaba.aliexpress.gundam.ocean.mtop.stream.response.GdmMtopStreamErrorResponse;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.common.io.net.akita.net.NetType;
import com.taobao.tao.stream.MtopBaseStreamEvent;
import com.taobao.tao.stream.MtopStreamErrorEvent;
import java.util.Map;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class e implements z10.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final a a = new a();

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public static final b a(GdmBaseException gdmBaseException) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-613396062") ? (b) iSurgeon.surgeon$dispatch("-613396062", new Object[]{e.a, gdmBaseException}) : new b(-1, gdmBaseException.getMessage(), gdmBaseException.getClass().getSimpleName(), null);
        }

        public static final b b(GdmServerStatusException gdmServerStatusException) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1771203558") ? (b) iSurgeon.surgeon$dispatch("1771203558", new Object[]{e.a, gdmServerStatusException}) : new b(gdmServerStatusException.code, gdmServerStatusException.getMessage(), gdmServerStatusException.getClass().getSimpleName(), null);
        }

        public static final b c(Exception exc) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-2143789733") ? (b) iSurgeon.surgeon$dispatch("-2143789733", new Object[]{e.a, exc}) : new b(-1, exc.getMessage(), exc.getClass().getSimpleName(), null);
        }

        public static final b d(GdmMtopStreamErrorResponse gdmMtopStreamErrorResponse) {
            String message;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-590981690")) {
                return (b) iSurgeon.surgeon$dispatch("-590981690", new Object[]{e.a, gdmMtopStreamErrorResponse});
            }
            MtopStreamErrorEvent mtopStreamErrorEvent = gdmMtopStreamErrorResponse.event;
            int i = mtopStreamErrorEvent != null ? ((MtopBaseStreamEvent) mtopStreamErrorEvent).netErrorCode : -1;
            Exception exc = gdmMtopStreamErrorResponse.exception;
            if (exc == null || (message = exc.getMessage()) == null) {
                message = "stream error";
            }
            Exception exc2 = gdmMtopStreamErrorResponse.exception;
            String simpleName = exc2 != null ? exc2.getClass().getSimpleName() : null;
            MtopStreamErrorEvent mtopStreamErrorEvent2 = gdmMtopStreamErrorResponse.event;
            return new b(i, message, simpleName, mtopStreamErrorEvent2 != null ? ((MtopBaseStreamEvent) mtopStreamErrorEvent2).retCode : null);
        }
    }

    @Override // z10.a
    public final void a(@NotNull m mVar, @NotNull l.c cVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2031629724")) {
            iSurgeon.surgeon$dispatch("2031629724", new Object[]{this, mVar, cVar});
            return;
        }
        kotlin.jvm.internal.i.f(mVar, "request");
        h hVar = new h(mVar.b(), mVar.b(), mVar.e(), NetType.POST);
        for (Map.Entry<String, String> entry : mVar.d().entrySet()) {
            hVar.putRequest(entry.getKey(), entry.getValue());
        }
        hVar.asyncStreamModeRequest(new g(cVar));
    }

    @Override // z10.a
    public final void b(@NotNull m mVar, @NotNull l.b bVar) {
        ec.l lVar;
        String str;
        com.alibaba.aliexpress.gundam.ocean.netscene.d dVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1135848191")) {
            iSurgeon.surgeon$dispatch("1135848191", new Object[]{this, mVar, bVar});
            return;
        }
        kotlin.jvm.internal.i.f(mVar, "request");
        f fVar = new f(mVar.b(), mVar.b(), mVar.e(), NetType.POST);
        fVar.setBizId("ProductList");
        fVar.setEnableThreadSwitchOpt(true);
        for (Map.Entry<String, String> entry : mVar.d().entrySet()) {
            fVar.putRequest(entry.getKey(), entry.getValue());
        }
        if (GdmNetConfig.e().l()) {
            com.alibaba.aliexpress.gundam.ocean.netscene.i.b().onPreExecute(fVar);
        }
        try {
            Object objB = oc.b.a.a().b(fVar);
            try {
                com.alibaba.aliexpress.gundam.ocean.netscene.b bVar2 = ((com.alibaba.aliexpress.gundam.ocean.netscene.e) fVar).rr;
                lVar = (bVar2 == null || (dVar = bVar2.b) == null) ? null : dVar.b;
            } catch (Exception unused) {
            }
            String str2 = InitSecurityBridge.BLANK_STRING;
            if (lVar != null) {
                try {
                    str = lVar.n;
                } catch (Exception unused2) {
                }
            } else {
                str = null;
            }
            if (str != null) {
                str2 = str;
            }
            if (objB instanceof JSONObject) {
                kotlin.jvm.internal.i.e(objB, "resultObject");
                bVar.a(new n.b((JSONObject) objB, lVar, str2));
            } else {
                if (!(objB instanceof String)) {
                    bVar.a(new n.a(new b(-1, "unknown response type", objB != null ? objB.getClass().getSimpleName() : null, null)));
                    return;
                }
                JSONObject object = JSON.parseObject((String) objB);
                if (object != null) {
                    bVar.a(new n.b(object, lVar, str2));
                } else {
                    bVar.a(new n.a(new b(-1, "response parse failed", null, null)));
                }
            }
        } catch (GdmBaseException e) {
            bVar.a(new n.a(a.a(e)));
        } catch (Exception e2) {
            bVar.a(new n.a(a.c(e2)));
        } catch (GdmServerStatusException e3) {
            bVar.a(new n.a(a.b(e3)));
        }
    }
}
