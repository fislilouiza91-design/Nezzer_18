package ny;

import com.alibaba.aliexpress.gundam.ocean.exception.GdmBaseException;
import com.alibaba.aliexpress.gundam.ocean.exception.GdmServerStatusException;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.common.io.net.akita.net.NetType;
import ec.l;
import java.util.function.BiConsumer;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class h {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Metadata(d1 = {"\u0000\u000f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"ny/h$a", "Lva0/a;", InitSecurityBridge.BLANK_STRING, "harness-ae-recommend_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class a extends va0.a<String> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public a() {
            super("AeRecommend", "mtop.relationrecommend.AliexpressRecommend.recommend", "1.0", NetType.POST);
        }

        public final Object parseResponse(String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1845820883")) {
                return (String) iSurgeon.surgeon$dispatch("-1845820883", new Object[]{this, str});
            }
            i.f(str, "response");
            return str;
        }
    }

    public final String a(a aVar) {
        Object obj;
        com.alibaba.aliexpress.gundam.ocean.netscene.d dVar;
        l lVar;
        Object obj2 = InitSecurityBridge.BLANK_STRING;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1726000953")) {
            return (String) iSurgeon.surgeon$dispatch("-1726000953", new Object[]{this, aVar});
        }
        try {
            com.alibaba.aliexpress.gundam.ocean.netscene.b bVar = ((com.alibaba.aliexpress.gundam.ocean.netscene.e) aVar).rr;
            String str = (bVar == null || (dVar = bVar.b) == null || (lVar = dVar.b) == null) ? null : lVar.n;
            if (str == null) {
                str = InitSecurityBridge.BLANK_STRING;
            }
            obj = Result.constructor-impl(str);
        } catch (Throwable th) {
            obj = Result.constructor-impl(kotlin.g.a(th));
        }
        if (!Result.isFailure-impl(obj)) {
            obj2 = obj;
        }
        return (String) obj2;
    }

    /* JADX WARN: Type inference failed for: r4v1, types: [ny.g] */
    @NotNull
    public final oy.c b(@NotNull oy.g gVar) {
        oy.c cVar;
        JSONObject object;
        String str = InitSecurityBridge.BLANK_STRING;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1610752408")) {
            return (oy.c) iSurgeon.surgeon$dispatch("1610752408", new Object[]{this, gVar});
        }
        i.f(gVar, "request");
        try {
            final a aVar = new a();
            c.a.a(gVar).forEach(new BiConsumer() { // from class: ny.g
                @Override // java.util.function.BiConsumer
                public final void accept(Object obj, Object obj2) {
                    aVar.putRequest((String) obj, (String) obj2);
                }
            });
            Object objB = oc.b.a.a().b(aVar);
            if (objB instanceof JSONObject) {
                object = (JSONObject) objB;
            } else {
                object = objB instanceof String ? JSON.parseObject((String) objB) : null;
            }
            return new oy.c(4, object, a(aVar), null);
        } catch (GdmServerStatusException e) {
            String message = e.getMessage();
            if (message != null) {
                str = message;
            }
            cVar = new oy.c(3, null, null, str);
            return cVar;
        } catch (GdmBaseException e2) {
            String message2 = e2.getMessage();
            if (message2 != null) {
                str = message2;
            }
            cVar = new oy.c(3, null, null, str);
            return cVar;
        } catch (Exception e3) {
            String message3 = e3.getMessage();
            if (message3 != null) {
                str = message3;
            }
            cVar = new oy.c(3, null, null, str);
            return cVar;
        }
    }
}
